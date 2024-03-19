/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Debtors;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Admin
 */
public class DaoDebt {

    private DBContext db;

    public DaoDebt() {
        db = DBContext.getInstance();
    }

    public int totalDebt(int userID) {
        int n = 0;
        String query = "SELECT COUNT(*) FROM Debtors WHERE userID = " + userID + "AND isConfirm = 1";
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

    public int totalDebtSearchByName(int userID, String keyword) {
        int n = 0;
        String query = "SELECT COUNT(*) FROM Debtors WHERE userID = " + userID + " and ( partnerName like '%" + keyword + "%' )";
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

    public ArrayList<Debtors> pagingDebt(int index, int userID) {
        ArrayList<Debtors> list = new ArrayList();
        String query = "SELECT * "
                + " FROM Debtors"
                + " WHERE userID = ? AND isConfirm = 1"
                + " ORDER BY createdDate DESC "
                + " LIMIT ?, 5";
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ps.setInt(1, userID);
            ps.setInt(2, (index - 1) * 5);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int uid = rs.getInt("userID");
                String partnerName = rs.getString("partnerName");
                String partnerAddress = rs.getString("partnerAddress");
                String partnerPhone = rs.getString("partnerPhone");
                String partnerEmail = rs.getString("partnerEmail");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String createBy = rs.getString("createdBy");
                int isDelete = rs.getInt("isDelete");
                Timestamp deleteAt = rs.getTimestamp("deletedAt");
                String deleteBy = rs.getString("deletedBy");
                String description = rs.getString("description");
                int debtorID = rs.getInt("debtorID");
                Double totalAmount = rs.getDouble("totalAmount");
                int isConfirm = rs.getInt("isConfirm");
                list.add(new Debtors(id, uid, partnerName, partnerAddress,
                        partnerPhone, partnerEmail, totalAmount, createdDate, createBy,
                        isDelete, deleteAt, deleteBy, description, debtorID, isConfirm));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return list;
    }

    public int addDebt(Debtors debt) {
        int n = 0;
        String sql = "INSERT INTO IS1704_ISP391_G2_1.Debtors "
                + "(id, userID, partnerName, partnerAddress, partnerPhone, partnerEmail, "
                + " createdDate, createdBy, isDelete, deletedAt, deletedBy, description, totalAmount, debtorID, isConfirm) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, debt.getDebtID());
            pre.setInt(2, debt.getUid());
            pre.setString(3, debt.getPartnerName());
            pre.setString(4, debt.getPartnerAddress());
            pre.setString(5, debt.getPartnerPhone());
            pre.setString(6, debt.getPartnerEmail());
            pre.setTimestamp(7, debt.getCreatedDate());
            pre.setString(8, debt.getCreateBy());
            pre.setInt(9, debt.getIsDelete());
            pre.setTimestamp(10, debt.getDeleteAt());
            pre.setString(11, debt.getDeleteBy());
            pre.setString(12, debt.getDescription());
            pre.setDouble(13, debt.getTotalAmount());
            pre.setInt(14, debt.getDebtorID());
            pre.setInt(15, debt.getIsConfirm());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public int updateDebt(Debtors debt){
        int n = 0;
        String sql = "UPDATE Debtors "
                + "SET partnerName = ? "
                + ", partnerAddress = ? "
                + ", partnerPhone = ?"
                + ", partnerEmail = ?"
                + ", description = ? "
                + "  WHERE id = ?";
        
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setString(1, debt.getPartnerName());
            pre.setString(2, debt.getPartnerAddress());
            pre.setString(3, debt.getPartnerPhone());
            pre.setString(4, debt.getPartnerEmail());
            pre.setString(5, debt.getDescription());
            pre.setInt(6, debt.getDebtID());
            n = pre.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return n;
    }
    
    public int deleteDebt(Debtors debt){
        int n = 0;
        String sql = "UPDATE Debtors "
                + "  SET isDelete = ? "
                + "  WHERE id = ?";
        
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, debt.getIsDelete());
            pre.setInt(2, debt.getDebtID());
            n = pre.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return n;
    }
    
    public Debtors getDebtor(int debtID) {
        Debtors debt = new Debtors();
        String query = "SELECT * "
                + " FROM Debtors"
                + " WHERE id = ? ";

        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ps.setInt(1, debtID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int uid = rs.getInt("userID");
                String partnerName = rs.getString("partnerName");
                String partnerAddress = rs.getString("partnerAddress");
                String partnerPhone = rs.getString("partnerPhone");
                String partnerEmail = rs.getString("partnerEmail");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String createBy = rs.getString("createdBy");
                int isDelete = rs.getInt("isDelete");
                Timestamp deleteAt = rs.getTimestamp("deletedAt");
                String deleteBy = rs.getString("deletedBy");
                String description = rs.getString("description");
                int debtorID = rs.getInt("debtorID");
                Double totalAmount = rs.getDouble("totalAmount");
                int isConfirm = rs.getInt("isConfirm");
                debt = new Debtors(id, uid, partnerName, partnerAddress,
                        partnerPhone, partnerEmail, totalAmount, createdDate, createBy,
                        isDelete, deleteAt, deleteBy, description, debtorID, isConfirm);
                
                
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return debt;
    }
    
    public Debtors getDebtorByUserName (int userDebtorID, int userID){
        Debtors debt = null;
        String query = "SELECT * "
                + " FROM Debtors"
                + " WHERE debtorID = ? AND userID = ?";

        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ps.setInt(1, userDebtorID);
            ps.setInt(2, userID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int uid = rs.getInt("userID");
                String partnerName = rs.getString("partnerName");
                String partnerAddress = rs.getString("partnerAddress");
                String partnerPhone = rs.getString("partnerPhone");
                String partnerEmail = rs.getString("partnerEmail");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String createBy = rs.getString("createdBy");
                int isDelete = rs.getInt("isDelete");
                Timestamp deleteAt = rs.getTimestamp("deletedAt");
                String deleteBy = rs.getString("deletedBy");
                String description = rs.getString("description");
                int debtorID = rs.getInt("debtorID");
                Double totalAmount = rs.getDouble("totalAmount");
                int isConfirm = rs.getInt("isConfirm");
                debt = new Debtors(id, uid, partnerName, partnerAddress,
                        partnerPhone, partnerEmail, totalAmount, createdDate, createBy,
                        isDelete, deleteAt, deleteBy, description, debtorID, isConfirm);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return debt;
    }
    
    public ArrayList<Debtors> filterAndSortDebtors(int index, int uid, String keyword, String sortPartnerName, String sortTotalAmount, String sortCreateDate) {
        ArrayList<Debtors> debtorsList = new ArrayList<>();
        String sql = "SELECT * FROM Debtors WHERE userID = ? AND isConfirm = 1 ";

        if (keyword != null && !keyword.isEmpty()) {
            sql += "AND partnerName LIKE ? ";
        }

        // Thêm điều kiện ORDER BY dựa trên giá trị của các dropdown
        if (sortPartnerName != null && !sortPartnerName.isEmpty()) {
            switch (sortPartnerName) {
                case "sortByPartnerNameAsc":
                    sql += "ORDER BY partnerName ASC";
                    break;
                case "sortByPartnerNameDesc":
                    sql += "ORDER BY partnerName DESC";
                    break;
                default:
                    // Default sorting option
                    break;
            }
        } else if (sortTotalAmount != null && !sortTotalAmount.isEmpty()) {
            switch (sortTotalAmount) {
                case "sortByTotalAmountAsc":
                    sql += "ORDER BY totalAmount ASC";
                    break;
                case "sortByTotalAmountDesc":
                    sql += "ORDER BY totalAmount DESC";
                    break;
                default:
                    // Default sorting option
                    break;
            }
        } else if (sortCreateDate != null && !sortCreateDate.isEmpty()) {
            switch (sortCreateDate) {
                case "sortByCreateDateAsc":
                    sql += "ORDER BY createdDate ASC";
                    break;
                case "sortByCreateDateDesc":
                    sql += "ORDER BY createdDate DESC";
                    break;
                default:
                    // Default sorting option
                    break;
            }
        }

        sql += " LIMIT " + (index - 1) * 5 + ", 5";

        try ( PreparedStatement ps = db.getConnection().prepareStatement(sql)) {
            ps.setInt(1, uid);
            if (keyword != null && !keyword.isEmpty()) {
                ps.setString(2, "%" + keyword + "%");
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                debtorsList.add(new Debtors(rs.getInt(1), rs.getInt(2), rs.getString(3),
                        rs.getString(4), rs.getString(5), rs.getString(6),  rs.getDouble(13),
                        rs.getTimestamp(7), rs.getString(8), rs.getInt(9), rs.getTimestamp(10), rs.getString(11), rs.getString(12), rs.getInt(14), rs.getInt(15)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return debtorsList;
    }

    public static void main(String[] args) {
        DaoDebt dao = new DaoDebt();
//        ArrayList<Debtors> listSearch = dao.pagingDebt(1, 3);
//        for (Debtors debt : listSearch) {
//            System.out.println(debt);
//        }
//        Debtors debt = dao.getDebtorByUserName(12,2);
//        System.out.println(debt);
//        int n = dao.updateDebt(debt);
//        System.out.println(n);
    }

}
