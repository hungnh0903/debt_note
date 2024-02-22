/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Debt;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ASUS
 */
public class DAODebt {

    private DBContext db;

    public DAODebt() {
        db = DBContext.getInstance();
    }

    public int totalDebt(int userID) {
        int n = 0;
        String query = "SELECT COUNT(*) FROM Debts WHERE userID = "+ userID;
        try {
            Statement state = db.getConnection().createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = state.executeQuery(query);

            while (rs.next()) {
                n = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return n;
    }
    
    public int totalDebtSearch(int userID, String keyword) {
        int n = 0;
        String query = "SELECT COUNT(*) FROM Debts WHERE userID = " + userID+" and ( partnerName like '%" + keyword + "%' )";
        try {
            Statement state = db.getConnection().createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = state.executeQuery(query);

            while (rs.next()) {
                n = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return n;
    }

    public ArrayList pagingDebt(int index, int userID) {
        ArrayList<Debt> list = new ArrayList();
        String query = "SELECT * FROM Debts "
                + " WHERE userID = " + userID
                + " ORDER BY createdDate DESC"
                + " LIMIT ?, 3;";
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ps.setInt(1, (index - 1) * 3);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int uid = rs.getInt("userID");
                String partnerName = rs.getString("partnerName");
                int partnerType = rs.getInt("partnerType");
                String partnerAddress = rs.getString("partnerAddress");
                String partnerPhone = rs.getString("partnerPhone");
                String partnerEmail = rs.getString("partnerEmail");
                double totalAmount = rs.getDouble("totalAmount");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String createBy = rs.getString("createdBy");
                int isDelete = rs.getInt("isDelete");
                Timestamp deleteAt = rs.getTimestamp("deletedAt");
                String deleteBy = rs.getString("deletedBy");
                String description = rs.getString("description");
                Timestamp dueDate = rs.getTimestamp("dueDate");
                list.add(new Debt(id, uid, partnerName, partnerType, partnerAddress,
                        partnerPhone, partnerEmail, totalAmount, createdDate, createBy,
                        isDelete, deleteAt, deleteBy, description, dueDate));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return list;
    }
    
    public ArrayList<Debt> search(int index,int userID,String keyword) {
        ArrayList<Debt> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate "
                    + " from Debts "
                    + " where userID = "+userID+" and ( partnerName like '%" + keyword + "%' )"
                    + " ORDER BY createdDate DESC"
                    + " LIMIT "+(index - 1) * 3+", 3;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debt(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            db.closeConnection();
        }

        return listDebts;
    }
    
    public int addDebt(Debt dept){
        int n = 0;
        String sql = "INSERT INTO IS1704_ISP391_G2_1.Debts "
                + "(id, userID, partnerName, partnerType, partnerAddress, partnerPhone, partnerEmail, totalAmount, "
                + " createdDate, createdBy, isDelete, deletedAt, deletedBy, description, dueDate) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, dept.getDeptId());
            pre.setInt(2, dept.getUid());
            pre.setString(3, dept.getPartnerName());
            pre.setInt(4, dept.getPartnerType());
            pre.setString(5, dept.getPartnerAddress());
            pre.setString(6, dept.getPartnerPhone());
            pre.setString(7, dept.getPartnerEmail());
            pre.setDouble(8, dept.getTotalAmount());
            pre.setTimestamp(9, dept.getCreatedDate());
            pre.setString(10, dept.getCreateBy());
            pre.setInt(11, dept.getIsDelete());
            pre.setTimestamp(12, dept.getDeleteAt());
            pre.setString(13, dept.getDeleteBy());
            pre.setString(14, dept.getDescription());
            pre.setTimestamp(15, dept.getDueDate());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public static void main(String[] args) {
        DAODebt dao = new DAODebt();
        int n = dao.totalDebt(3);
        System.out.println(n);
//        ArrayList<Dept> list = dao.pagingDebt(3);
//        for (Debt dept : list) {
//            System.out.println(dept);
//        }
//        Instant instant = Instant.now();
//        Timestamp createdDate = Timestamp.from(instant);
//        
//        Debt debt = new Debt(0, 1, "Tu", 1, "Long Bien", "012345555", "tu@gmail.com", 2509000, 
//                createdDate, "Hung", 0, null, null, "Nho tra tien", null);
//        int m = dao.addDebt(debt);
//        System.out.println(m);
    }
}
