package utils;

//import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DS {
    public static final String DEFAULT_CONFIG = "config/maisonConfig.postgres.prop";

//    private DS() {
//        System.out.println("DS: loading DEFAULT_CONFIG...");
//        try{
//            Properties config = loadConfig(DEFAULT_CONFIG);
//            connect(config);
//        }
//        catch(IOException e){
//            System.out.println("DS: invalid default config: " + e.getMessage());
//        }
//    }

    /** Imports Properties from ressources folder (does not load to DS, must is further loaded with connect(Properties))
     * @param ressourcePath Path to the ressource from src/main/resources
     * @return Properties imported from the ressource file
     * @throws IOException If file is not found
     */
    public static Properties loadConfig(String ressourcePath) throws IOException {
        Properties props = new Properties();
        try (InputStream input = DS.class.getClassLoader()
                .getResourceAsStream(ressourcePath)) {
            if (input == null) {
                throw new IOException("File not found: config/config.prop");
            }
            props.load(input);  // Load properties file
        }
        return props;
    }

//    public boolean connect(Properties config) {
//        String url = config.getProperty("url");
//        String login = config.getProperty("login");
//        String password = config.getProperty("password");
//        String sqlDriver = config.getProperty("driver");
//        return connect(url, login, password, sqlDriver);
//    }


//    public boolean connect(String url, String login, String password, String driver) {
//        try {
//            Class.forName(driver);
//            this.con = DriverManager.getConnection(url, login, password);
//            System.out.println("DS: Connected to database!");
//            return true;
//        } catch (Exception e) {
//            System.out.println("DS: could not connect: " + e.getMessage());
//            return false;
//        }
//    }

//    public static DS getInstance() {
//        try {
//            if (instance == null || instance.con == null || instance.con.isClosed()) {
//                instance = new DS();
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return instance;
//    }
//
    public static Connection getConnection() throws SQLException {
        try {
            return getConnection(loadConfig(DEFAULT_CONFIG));
        } catch (IOException e) {
            System.out.printf("Connection error: %s", e.getMessage());
            return null;
        }
    }
    public static Connection getConnection(Properties config) throws SQLException {
        String url = config.getProperty("url");
        String login = config.getProperty("login");
        String password = config.getProperty("password");
        String sqlDriver = config.getProperty("driver");
        return getConnection(url, login, password, sqlDriver);
    }

    public static Connection getConnection(String url, String login, String password, String sqlDriver) throws SQLException {
        Connection con;
        try {
            Class.forName(sqlDriver);
            con = DriverManager.getConnection(url, login, password);
            System.out.println("DS: Connected to database!");
            return con;
        } catch (ClassNotFoundException e) {
            System.out.println("DS: could not find driver: " + e.getMessage());
            return null;
        }
    }
}
