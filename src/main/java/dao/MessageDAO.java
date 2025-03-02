package dao;


import org.intellij.lang.annotations.Language;
import pojo.Message;
import utils.Connector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public static void addMessage(String uid, Integer gid, String content) {
        @Language("SQL") String sql = "INSERT INTO message(author_uid, sent_in_gid, content, date) VALUES (?, ?, ?, NOW())";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);
            con.setInt(2, gid);
            con.setString(3, content);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void addMessage(String uid, Integer gid, Integer iid, String content) {
        @Language("SQL") String sql = "INSERT INTO message(author_uid, sent_in_gid, iid, content, date) VALUES (?, ?, ?, ?, NOW())";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);
            con.setInt(2, gid);
            con.setInt(3, iid);
            con.setString(4, content);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static int addPicture(byte[] image, String image_type) {
        @Language("SQL") String sql = "INSERT INTO picture(image, image_type) VALUES (?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setBytes(1, image);
            con.setString(2, image_type);

            con.executeUpdate();

            @Language("SQL") String sql2 = "SELECT iid FROM picture WHERE image = ? AND image_type = ?";
            try (Connector con2 = new Connector(sql2)) {
                con2.setBytes(1, image);
                con2.setString(2, image_type);
                ResultSet queryResult = con2.executeQuery();
                if (queryResult.next()) {
                    return queryResult.getInt("iid");
                }
            } catch (Exception e) {
                System.out.println("Query failed: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return -1;
    }

    public static byte[] getImage(int iid) {
        @Language("SQL") String sql = "SELECT image FROM picture WHERE iid = ?";

        try (Connector con = new Connector(sql)) {
            con.setInt(1, iid);
            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return queryResult.getBytes("image");
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

    public static String getImageType(int iid) {
        @Language("SQL") String sql = "SELECT image_type FROM picture WHERE iid = ?";

        try (Connector con = new Connector(sql)) {
            con.setInt(1, iid);
            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return queryResult.getString("image_type");
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

//    public static Message getMessage(String mid) {
//        @Language("SQL")
//        String sql = "SELECT * FROM message WHERE mid = ?";
//
//        try(Connector con = new Connector(sql)) {
//            con.setString(1, mid);
//
//            ResultSet queryResult = con.executeQuery();
//            if (queryResult.next()) {
//                return new Message(
//                        queryResult.getString("content"),
//                        queryResult.getString("mid"),
//                        queryResult.getString("author_uid"),
//                        queryResult.getString("sent_in_gid"),
//                        queryResult.getString("date")
//                );
//            }
//        } catch (Exception e) {
//            System.out.println("Query failed: " + e.getMessage());
//        }
//        return null;
//    }

    public static void removeMessageContent(String mid) {
        @Language("SQL") String sql = "UPDATE message SET content = '<deleted message>' WHERE mid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, mid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

//    public static List<Message> getAllMLUserMessages(String uid) {
//        @Language("SQL")
//        String sql = "SELECT * FROM message WHERE author_uid = ?";
//
//        List<Message> messages = new ArrayList<>();
//
//        try(Connector con = new Connector(sql)) {
//            con.setString(1, uid);
//            ResultSet queryResult = con.executeQuery();
//
//            while (queryResult.next()) {
//                messages.add(new Message(
//                        queryResult.getString("content"),
//                        queryResult.getString("mid"),
//                        queryResult.getString("author_uid"),
//                        queryResult.getString("sent_in_gid"),
//                        queryResult.getString("date")
//                ));
//            }
//        } catch (Exception e) {
//            System.out.println("Query failed: " + e.getMessage());
//        }
//        return messages;
//    }

    public static List<Message> getAllGroupChatMessages(int gid) {
        @Language("SQL")
        String sql = "SELECT mid, author_uid, sent_in_gid, content, date, mluser.pseudo AS author_pseudo, message.iid " +
                "FROM message INNER JOIN mluser ON message.author_uid = mluser.uid " +
                "WHERE sent_in_gid = ? " +
                "ORDER BY date DESC ";

        List<Message> messages = new ArrayList<>();

        try (Connector con = new Connector(sql)) {
            con.setInt(1, gid);
            ResultSet queryResult = con.executeQuery();

            while (queryResult.next()) {
                messages.add(new Message(queryResult));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return messages;
    }

    public static void deleteMessage(String mid) {
        @Language("SQL") String sql = "delete FROM message WHERE mid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, mid);
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

}
