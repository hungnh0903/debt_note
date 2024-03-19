/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Notification;
import entity.User_Notification;
import entity.Users;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author QUYNH TRANG
 */
public class DaoReciever {

    private DAOUser daoUsers;
    private DAOMessage daoMess;
    private DBContext db;

    public DaoReciever() {
        db = DBContext.getInstance();
        daoUsers = new DAOUser();  // Khởi tạo daoUsers
        daoMess = new DAOMessage();  // Khởi tạo daoMess
    }

    public int insertReciever(User_Notification use_noti) {
        int n = 0;
        String sql = "INSERT INTO `IS1704_ISP391_G2_1`.`User_notifications`\n"
                + "(`id`,`userID`,`messageID`,`isDelete`,`deleteAt`)\n"
                + "VALUES (?,?,?,?,?);";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, use_noti.getUserNotiId());
            pre.setInt(2, use_noti.getUser().getUid());
            pre.setInt(3, use_noti.getNoti().getMessId());
            pre.setInt(4, use_noti.getIsDelete());
            pre.setTimestamp(5, use_noti.getDeleteAt());
            n = pre.executeUpdate();
            System.out.println(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            db.closeConnection();
        }

        return n;
    }

    public int deleteReciever(int id) {
        int n = 0;
        String sql = "DELETE FROM `IS1704_ISP391_G2_1`.`User_notifications`\n"
                + "WHERE id = " + id;
        try {
            Statement state = db.getConnection().createStatement();
            n = state.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return n;
    }

    public Vector<User_Notification> getRecieverAll(String sql) {
        Vector<User_Notification> vector = new Vector<>();
        try {
            Statement state = db.getConnection().createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = state.executeQuery(sql);

            while (rs.next()) {
                int user = rs.getInt("userID");
                int noti = rs.getInt("messageID");

                vector.add(new User_Notification(rs.getInt("id"), daoUsers.selectUserByUserId(user),
                        daoMess.selectById(noti), rs.getTimestamp("createdAt"), rs.getInt("isDelete"),
                        rs.getTimestamp("deleteAt"), rs.getString("deleteBy"), rs.getInt("isConfirm")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        }

        return vector;

    }

    public void deleteNotification(int userId, int messageId) {
        try {
            // Cập nhật trạng thái xóa là 1
                String updateSql = "UPDATE User_notifications SET isDelete = 1, deleteAt = ? WHERE id = ?";

                PreparedStatement updateStmt = db.getConnection().prepareStatement(updateSql);
                updateStmt.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
                updateStmt.setInt(2, messageId);

                updateStmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {

            db.closeConnection();
        }
    }

    public void updateConfirmNotification(int userId, int messageId) {
        try {
            // Cập nhật trạng thái xóa là 1
                String updateSql = "UPDATE User_notifications SET isConfirm = 1 WHERE id = ?";

                PreparedStatement updateStmt = db.getConnection().prepareStatement(updateSql);
                updateStmt.setInt(1, messageId);

                updateStmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
    }
    
    public static void main(String[] args) {
        int n = 0;
        DaoReciever dao = new DaoReciever();
        DAOUser daoUser = new DAOUser();
        DAOMessage daoMess = new DAOMessage();
        Users user = new Users();

        dao.deleteNotification(19, 5);
        //        Vector<User_Notification> vector = dao.getRecieverAll("SELECT * FROM IS1704_ISP391_G2_1.User_notifications");
        //        if (vector != null & !vector.isEmpty()) {
        //            for (User_Notification user_Notification : vector) {
        //                System.out.println(user_Notification);
        //            }

    }
}
