package dao;

import org.intellij.lang.annotations.Language;
import pojo.Image;
import utils.Connector;

import java.sql.ResultSet;

public class ImageDAO {

	public static int addPicture(Image image) {
		@Language("SQL") String sql = "INSERT INTO picture(image) VALUES (?)";

		try (Connector con = new Connector(sql)) {
			con.setBytes(1, image.getData());

			con.executeUpdate();

			@Language("SQL") String sql2 = "SELECT iid FROM picture WHERE image = ?";
			try (Connector con2 = new Connector(sql2)) {
				con2.setBytes(1, image.getData());
				ResultSet queryResult = con2.executeQuery();
				if (queryResult.next()) {
					return queryResult.getInt("iid");
				}
			} catch (Exception e) {
				System.out.println("Query failed: " + e.getMessage());
			}

		} catch (Exception e) {
			System.out.println("addPicture failed: " + e.getMessage());
		}
		return -1;
	}

	public static Image getImage(int iid) {
		@Language("SQL") String sql = "SELECT image FROM picture WHERE iid = ?";
		Image res = new Image();
		try (Connector con = new Connector(sql)) {
			con.setInt(1, iid);
			ResultSet queryResult = con.executeQuery();
			if (queryResult.next()) {
				res.setData(queryResult.getBytes("image"));
			}
		} catch (Exception e) {
			System.out.println("getImage failed: " + e.getMessage());
		}
		return res;
	}

	//    public static boolean userCanSeeImage(int iid, String uid) {
	//
	//        @Language("SQL") String sql1 = "SELECT iid FROM mluser WHERE uid = ? AND iid = ?";
	//        try (Connector con = new Connector(sql1)) {
	//            con.setString(1, uid);
	//            con.setInt(2, iid);
	//            ResultSet queryResult1 = con.executeQuery();
	//            if (queryResult1.next()) return true;
	//        } catch (Exception e) {
	//            System.out.println("userCanSeeImage failed: " + e.getMessage());
	//        }
	//
	//        @Language("SQL") String sql2 = "SELECT iid FROM groupchat WHERE gid IN (SELECT gid FROM member_of WHERE uid = ?) AND iid = ?";
	//        try (Connector con = new Connector(sql2)) {
	//            con.setString(1, uid);
	//            con.setInt(2, iid);
	//            ResultSet queryResult2 = con.executeQuery();
	//            if (queryResult2.next()) return true;
	//        } catch (Exception e) {
	//            System.out.println("userCanSeeImage failed: " + e.getMessage());
	//        }
	//
	//        @Language("SQL") String sql3 = "SELECT iid FROM message WHERE sent_in_gid IN (SELECT gid FROM member_of WHERE uid = ?) AND iid = ?";
	//        try (Connector con = new Connector(sql3)) {
	//            con.setString(1, uid);
	//            con.setInt(2, iid);
	//            ResultSet queryResult3 = con.executeQuery();
	//            if (queryResult3.next()) return true;
	//        } catch (Exception e) {
	//            System.out.println("userCanSeeImage failed: " + e.getMessage());
	//        }
	//
	//        @Language("SQL") String sql4 = "SELECT mluser.iid FROM mluser where mluser.uid IN (SELECT DISTINCT mo1.uid FROM member_of AS mo1 WHERE mo1.gid IN (SELECT DISTINCT mo2.gid FROM member_of AS mo2 WHERE mo2.uid=?)) AND mluser.iid = ?";
	//        try (Connector con = new Connector(sql4)) {
	//            con.setString(1, uid);
	//            con.setInt(2, iid);
	//            ResultSet queryResult4 = con.executeQuery();
	//            if (queryResult4.next()) return true;
	//        } catch (Exception e) {
	//            System.out.println("userCanSeeImage failed: " + e.getMessage());
	//        }
	//        return false;
	//    }
	public static boolean userCanSeeImage(int iid, String uid) {
		@Language("SQL") String sql = """
					SELECT 1 WHERE EXISTS (SELECT 1 FROM mluser WHERE uid = ? AND iid = ?)
					OR EXISTS (
						SELECT 1 FROM groupchat gc
						INNER JOIN member_of mo ON gc.gid = mo.gid
						WHERE mo.uid = ? AND gc.iid = ?
					)
					OR EXISTS (
						SELECT 1 FROM message m
						INNER JOIN member_of mo ON m.sent_in_gid = mo.gid
						WHERE mo.uid = ? AND m.iid = ?
					)
					OR EXISTS (
						SELECT 1 FROM mluser m
						INNER JOIN member_of mo1 ON m.uid = mo1.uid
						INNER JOIN member_of mo2 ON mo1.gid = mo2.gid
						WHERE mo2.uid = ? AND m.iid = ?
					)
				""";
		//OK On l'a optimisée par IA
		try (Connector con = new Connector(sql)) {
			// Parameters (same order as query placeholders)
			con.setString(1, uid);   // mluser.uid
			con.setInt(2, iid);       // mluser.iid
			con.setString(3, uid);    // groupchat user's groups
			con.setInt(4, iid);       // groupchat.iid
			con.setString(5, uid);    // message user's groups
			con.setInt(6, iid);       // message.iid
			con.setString(7, uid);    // shared groups user
			con.setInt(8, iid);       // mluser.iid (shared groups)

			ResultSet rs = con.executeQuery();
			return rs.next();
		} catch (Exception e) {
			System.out.println("userCanSeeImage failed: " + e.getMessage());
			return false;
		}
	}

	public static void deleteCurrentPP(String uid) {
		@Language("SQL") String sql1 = "DELETE FROM picture WHERE iid = (SELECT iid FROM mluser WHERE uid = ?)";

		try (Connector con = new Connector(sql1)) {
			con.setString(1, uid);
			con.executeUpdate();
		} catch (Exception e) {
			System.out.println("deleteImage failed: " + e.getMessage());
		}

		@Language("SQL") String sql2 = "UPDATE mluser SET iid = 1 WHERE uid = ?";
		try (Connector con = new Connector(sql2)) {
			con.setString(1, uid);
			con.executeUpdate();
		} catch (Exception e) {
			System.out.println("deleteImage failed: " + e.getMessage());
		}
	}

	public static void deleteUnreferencedImages() {
		// Récupérer toutes les images de la table picture
		@Language("SQL") String getAllImagesSql = "SELECT iid FROM picture";
		// Vérifier si l'image est référencée dans mluser
		@Language("SQL") String checkMlUserSql = "SELECT 1 FROM mluser WHERE iid = ?";
		// Vérifier si l'image est référencée dans groupchat
		@Language("SQL") String checkGroupChatSql = "SELECT 1 FROM groupchat WHERE iid = ?";
		// Vérifier si l'image est référencée dans message
		@Language("SQL") String checkMessageSql = "SELECT 1 FROM message WHERE iid = ?";
		// Supprimer l'image si elle n'est référencée nulle part
		@Language("SQL") String deleteImageSql = "DELETE FROM picture WHERE iid = ?";

		try (
				Connector getAllImagesCon = new Connector(getAllImagesSql);
				Connector checkMlUserCon = new Connector(checkMlUserSql);
				Connector checkGroupChatCon = new Connector(checkGroupChatSql);
				Connector checkMessageCon = new Connector(checkMessageSql);
				Connector deleteImageCon = new Connector(deleteImageSql)
		) {
			// Récupérer toutes les images
			ResultSet allImages = getAllImagesCon.executeQuery();
			while (allImages.next()) {
				int iid = allImages.getInt("iid");

				// Vérifier si l'image est référencée dans mluser
				checkMlUserCon.setInt(1, iid);
				ResultSet rsMlUser = checkMlUserCon.executeQuery();
				if (rsMlUser.next()) {
					continue; // L'image est référencée, on passe à la suivante
				}

				// Vérifier si l'image est référencée dans groupchat
				checkGroupChatCon.setInt(1, iid);
				ResultSet rsGroupChat = checkGroupChatCon.executeQuery();
				if (rsGroupChat.next()) {
					continue; // L'image est référencée, on passe à la suivante
				}

				// Vérifier si l'image est référencée dans message
				checkMessageCon.setInt(1, iid);
				ResultSet rsMessage = checkMessageCon.executeQuery();
				if (rsMessage.next()) {
					continue; // L'image est référencée, on passe à la suivante
				}

				// Si l'image n'est référencée nulle part, on la supprime
				deleteImageCon.setInt(1, iid);
				deleteImageCon.executeUpdate();
				System.out.println("Image with iid " + iid + " has been deleted as it was not referenced anywhere.");
			}
		} catch (Exception e) {
			System.out.println("deleteUnreferencedImages failed: " + e.getMessage());
		}
	}

}
