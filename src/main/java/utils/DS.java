package utils;


import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Logger;
import com.jcraft.jsch.Session;
import dao.ImageDAO;
import dao.MessageDAO;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DS implements ServletContextListener {
    public static final String DEFAULT_DRIVER_CONFIG = "config.postgres.properties"; //NE PAS MODIFIER
    public static final String SSH_DRIVER_CONFIG = "config.postgresSSH.properties"; //NE PAS MODIFIER
    public static final String SSH_USER = "gabriel.redouin-innecco.etu";
    public static final String SSH_HOST = "tp.iutinfo.fr";
    public static final int DB_PORT = 5432;
    public static final String DB_HOST = "psqlserv.iut-infobio.priv.univ-lille1.fr";
    public static final int SSH_PORT = 22;
    //POUR SE CO EN SSH OU PAS
    public static final String USED_DRIVER_CONFIG = SSH_DRIVER_CONFIG;
    public static final boolean USE_TUNNEL = true;
    public static Session savedsession = null;

    public static boolean conLog = false;

    /**
     * Loads config from file to a Properties object
     *
     * @param configPath Path to the config from ../config
     * @return Properties imported from the ressource file
     * @throws IOException If file is not found
     */
    public static Properties loadConfig(String configPath) throws IOException {
        Properties props = new Properties();
        try (InputStream input = DS.class.getClassLoader().getResourceAsStream(configPath)) {
            if (input == null) {
                throw new IOException("File not found: " + configPath);
            }
            props.load(input);  // Load properties file
        }
        return props;
    }

    /**
     * Connects to database using the config found in {@link DS#USED_DRIVER_CONFIG}
     *
     * @return Connection to database
     */
    protected static Connection getConnection() {
        try {
            return getConnection(loadConfig(USED_DRIVER_CONFIG));
        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Connects to database using the config found in param
     *
     * @param config the config that will be used
     * @return Connection to database
     */
    protected static Connection getConnection(Properties config) {
        String url = config.getProperty("url");
        String login = config.getProperty("login");
        String password = config.getProperty("password");
        String sqlDriver = config.getProperty("driver");
        return getConnection(url, login, password, sqlDriver);
    }

    /**
     * Connects to database using the config found in parameters
     *
     * @param url       database url (ex:{@code postgresql://localhost:5432/matterBase})
     * @param login     database user login
     * @param password  database user password
     * @param sqlDriver database driver artifact (ex:{@code org.postgresql.Driver})
     * @return Connection to database
     */
    protected static Connection getConnection(String url, String login, String password, String sqlDriver) {
        Connection con;

        try {
            if (USE_TUNNEL) {
                if (savedsession == null || !savedsession.isConnected()) {
                    System.out.println("DS: Tunnel not found, creating tunnel");
                    DS.savedsession = createTunnel();
                } else {
                    if (conLog) System.out.print("(Using existing tunnel) ");
                }
            } else
                System.out.println("Tunnel is not enabled");
            Class.forName(sqlDriver);
            con = DriverManager.getConnection(url, login, password);
            if (conLog) System.out.println("[Connection successful]");
            return con;
        } catch (ClassNotFoundException e) {
            System.out.println("DS: could not find driver: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("DS: could not connect to database: " + e.getMessage());
        }
        return null;
    }

    protected static Session createTunnel() {
        return createTunnel(false);
    }

    protected static Session createTunnel(boolean log) {
        try {
            JSch jsch = new JSch();
            jsch.addIdentity("~/.ssh/id_rsa");
            if (log) {
                JSch.setLogger(new Logger() {
                    @Override
                    public boolean isEnabled(int level) {
                        return true;
                    }

                    @Override
                    public void log(int level, String message) {
                        System.out.println("[JSch] " + message);
                    }
                });
            }
            //            jsch.addIdentity("~/.ssh/id_rsa");
            Properties config = new Properties();

            config.put("kex", "curve25519-sha256,ecdh-sha2-nistp256");
            config.put("cipher.s2c", "chacha20-poly1305@openssh.com,aes128-ctr");
            config.put("cipher.c2s", "chacha20-poly1305@openssh.com,aes128-ctr");
            config.put("mac.s2c", "hmac-sha2-256");
            config.put("mac.c2s", "hmac-sha2-256");


            Session session = jsch.getSession(SSH_USER, SSH_HOST, SSH_PORT);
            session.setConfig("StrictHostKeyChecking", "no"); // For testing only
            session.setConfig(config);

            session.connect();
            session.setPortForwardingL(3333, DB_HOST, DB_PORT);
            return session;
        } catch (JSchException e) {
            System.out.println("Could not create tunnel : " + e.getMessage());
        }
        return null;
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            java.util.Enumeration<java.sql.Driver> drivers = DriverManager.getDrivers();
            while (drivers.hasMoreElements()) {
                java.sql.Driver driver = drivers.nextElement();
                if (driver.getClass().getName().equals("org.postgresql.Driver")) {
                    DriverManager.deregisterDriver(driver);
                }
            }
        } catch (SQLException e) {
            System.out.println("Couldn't destroy JDBC driver : " + e.getMessage());
        }

        if (savedsession != null && savedsession.isConnected()) {
            savedsession.disconnect();
        }
        ServletContextListener.super.contextDestroyed(sce);
    }

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        MessageDAO.cleanMessages();
        ImageDAO.deleteUnreferencedImages();
        ServletContextListener.super.contextInitialized(sce);
    }

    public static class InvalidConnectionException extends Exception {
        public InvalidConnectionException(String message) {
            super(message);
        }

        public InvalidConnectionException() {
            super();
        }
    }
}
