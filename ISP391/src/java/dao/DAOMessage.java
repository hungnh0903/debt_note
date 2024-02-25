/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Notification;
import entity.User_Notification;
import entity.Users;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author QUYNH TRANG
 */
public class DAOMessage {

    private DBContext db;

    public DAOMessage() {
        db = DBContext.getInstance();
    }

    public int insertMess(Notification noti) {
        int n = 0;
        String sql = "INSERT INTO `IS1704_ISP391_G2_1`.`Notifications`\n"
                + "(`id`,`messageType`,`senderID`,`messageContent`,`createdAt`,`isDelete`,\n"
                + "`deletedAt`,`deletedBy`)\n"
                + "VALUES (?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, noti.getMessId());
            pre.setString(2, noti.getMessType());
            pre.setInt(3, noti.getSenderId());
            pre.setString(4, noti.getMessContent());
            pre.setTimestamp(5, noti.getCreatedDate());
            pre.setInt(6, noti.getIsDelete());
            pre.setTimestamp(7, noti.getDeleteAt());
            pre.setString(8, noti.getDeleteBy());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public int updateMess(Notification noti) {
        int n = 0;
        String sql = "UPDATE `IS1704_ISP391_G2_1`.`Notifications`\n"
                + "SET\n"
                + "`messageType` = ?,\n"
                + "`senderID` = ?,\n"
                + "`messageContent` = ?,\n"
                + "`createdAt` = ?,\n"
                + "`isDelete` = ?,\n"
                + "`deletedAt` = ?,\n"
                + "`deletedBy` = ?\n"
                + "WHERE `id` = ?;";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setString(1, noti.getMessType());
            pre.setInt(2, noti.getSenderId());
            pre.setString(3, noti.getMessContent());
            pre.setTimestamp(4, noti.getCreatedDate());
            pre.setInt(5, noti.getIsDelete());
            pre.setTimestamp(6, noti.getDeleteAt());
            pre.setString(7, noti.getDeleteBy());
            pre.setInt(8, noti.getMessId());
            n = pre.executeUpdate();
            System.out.println(sql);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }

        return n;
    }

    public int deleteMess(int id) {
        int n = 0;
        String sql = "DELETE FROM `IS1704_ISP391_G2_1`.`Notifications`\n"
                + "WHERE id = " + id;
        try {
            Statement state = db.getConnection().createStatement();
            n = state.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return n;
    }

    public Vector<Notification> getAll(String sql) {
        Vector<Notification> vector = new Vector<>();
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                vector.add(new Notification(rs.getInt("id"), rs.getString("messageType"),
                        rs.getInt("senderID"), rs.getString("messageContent"),
                        rs.getTimestamp("createdAt"), rs.getInt("isDelete"),
                        rs.getTimestamp("deletedAt"), rs.getString("deletedBy")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return vector;
    }

    public Notification selectById(int id) {
        String sql = "SELECT * FROM IS1704_ISP391_G2_1.Notifications WHERE id =" + id;
        Vector<Notification> listMess = getAll(sql);
        if (listMess.isEmpty()) {
            return null;
        } else {
            return listMess.get(0);
        }
    }
    
    public Notification findBySender_Mess (int senderID, String messContent) {
        String sql = "SELECT * FROM IS1704_ISP391_G2_1.Notifications "
                + "WHERE senderID = "+ senderID +
                " AND messageContent = '"+ messContent +"'";
        Vector<Notification> listMess = getAll(sql);
        if (listMess.isEmpty()) {
            return null;
        } else {
            return listMess.get(0);
        }
    }

    public ResultSet getMessages(String sql) {
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    public static void main(String[] args) {
        int n;
        DAOMessage dao = new DAOMessage();
        Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
        n = dao.insertMess(new Notification(0, "Low Balance Alert", 1, "A low balance on your account"
                + "", currentTimestamp, 0, null, "admin"));
        if (n > 0) {
            System.out.println("insert successful");
        }
        Notification noti = dao.selectById(3);
        System.out.println(noti);
//        Vector<Notification> list = dao.getAll("SELECT * FROM IS1704_ISP391_G2_1.Notifications");
//        for (Notification notification : list) {
//            System.out.println(notification);
        }
    }
