/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Debt_Details;
import entity.Debtors;
import entity.Notification;
import entity.User_Notification;
import entity.Users;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Random;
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
                + "`deletedAt`,`deletedBy`,`note`)\n"
                + "VALUES (?,?,?,?,?,?,?,?,?)";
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
            pre.setString(9, noti.getNote());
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
                vector.add(new Notification(rs.getInt("id"),
                        rs.getString("messageType"), rs.getInt("senderID"),
                        rs.getString("messageContent"),
                        rs.getTimestamp("createdAt"), rs.getInt("isDelete"),
                        rs.getTimestamp("deletedAt"), rs.getString("deletedBy"),
                        rs.getString("note")));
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
        ResultSet rs = null;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            rs = ps.executeQuery();
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return rs;
    }
    
    public Notification createNotiForDebtors(Debt_Details detail) { // ngưươi bị nợ
        DaoDebt daoDebt = new DaoDebt();
        DaoReciever daoReciever = new DaoReciever();
        DAOUser daoUser = new DAOUser();
        Debtors debtor = new Debtors();
        try {
            debtor = daoDebt.getDebtor(detail.getDeptId());
        } catch (Exception e) {
            e.printStackTrace();  // Print the full stack trace
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, e);
        } finally {
            db.closeConnection();
        }

        if (debtor == null) {
            System.err.println("Debtor is null for debt ID: " + detail.getDeptId());
            return null;
        } else {
            Notification noti = new Notification();
            noti.setMessType("Debt");
            noti.setSenderId(debtor.getUid());
            noti.setMessContent("You have just borrowed a debt " + detail.getAmount() + " from "
                    + daoUser.selectUserByUserId(debtor.getUid()).getUserName());
            Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
            noti.setCreatedDate(currentTimestamp);
            noti.setNote(String.valueOf(detail.getDeptRepayId()));
            insertMess(noti);
            noti = findBySender_Mess(noti.getSenderId(), noti.getMessContent());
            daoReciever.insertReciever(new User_Notification(0, daoUser.getUser("select * from Users WHERE id = " + debtor.getDebtorID()), noti, currentTimestamp, 0, null, null, 0));
            return noti;
        }
    }

    public Notification createNotiForCreditor(Debt_Details detail) { // chủ nợ 
        DaoDebt daoDebt = new DaoDebt();
        DaoReciever daoReciever = new DaoReciever();
        DAOUser daoUser = new DAOUser();
        Debtors debtor = new Debtors();
        try {
            debtor = daoDebt.getDebtor(detail.getDeptId());
        } catch (Exception e) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, e);
        }
        System.out.println(debtor);
        Notification noti = new Notification();
        Vector<Users> vector = daoUser.getUsersInfo("SELECT * FROM IS1704_ISP391_G2_1.Users WHERE isAdmin = 1");
        if (vector.isEmpty()) {
            throw new IllegalArgumentException("Vector is empty");
        }

        // Sử dụng lớp Random để sinh ra một chỉ số ngẫu nhiên
        Random random = new Random();
        int randomIndex = random.nextInt(vector.size());
        Users admin = vector.get(randomIndex);
        noti.setSenderId(admin.getUid());
        noti.setMessType("Debt");
        if (debtor.getDebtorID() == 0) {
            return noti;
        }
        noti.setMessContent("You have just lended a debt "
                + detail.getAmount() + " to "
                + daoUser.selectUserByUserId(debtor.getDebtorID()).getUserName());
        Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
        noti.setCreatedDate(currentTimestamp);
        noti.setNote(String.valueOf(detail.getDeptRepayId()));
        insertMess(noti);
        noti = findBySender_Mess(noti.getSenderId(), noti.getMessContent());
        daoReciever.insertReciever(new User_Notification(0, daoUser.selectUserByUserId(debtor.getUid()), noti, currentTimestamp, 0, null, null, 0));
        return noti;
    }

    public Notification addNotiNewCreditor(Debtors debtor) { // thêm thông bôo xác nhận cho người bị nợ
        DaoReciever daoReciever = new DaoReciever();
        DAOUser daoUser = new DAOUser();
        Notification noti = new Notification();
        noti.setMessType("Debtors");
        noti.setSenderId(debtor.getUid());
        Users user = daoUser.selectUserByUserId(debtor.getDebtorID());
        noti.setMessContent(daoUser.selectUserByUserId(debtor.getUid()).getUserName() + " just created a debt transaction with " + user.getUserName());
        Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
        noti.setCreatedDate(currentTimestamp);
        String debtIDString = (debtor.getDebtID() != 0) ? String.valueOf(debtor.getDebtID()) : "";
        noti.setNote(debtIDString);
        insertMess(noti);
        noti = findBySender_Mess(noti.getSenderId(), noti.getMessContent());
        daoReciever.insertReciever(new User_Notification(0, daoUser.selectUserByUserId(debtor.getDebtorID()), noti, currentTimestamp, 0, null, null, 0));
        return noti;
    }
    
    public static void main(String[] args) {
        int n;
        DAOMessage dao = new DAOMessage();
        Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
//        n = dao.insertMess(new Notification(0, "Low Balance Alert", 1, "A low balance on your account"
//                + "", currentTimestamp, 0, null, "admin"));
//        if (n > 0) {
//            System.out.println("insert successful");
//        }
        Notification noti = dao.selectById(3);
        System.out.println(noti);
//        Vector<Notification> list = dao.getAll("SELECT * FROM IS1704_ISP391_G2_1.Notifications");
//        for (Notification notification : list) {
//            System.out.println(notification);
        }
    }
