/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Debtors;
import entity.Debt_Details;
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

    public int totalDebtSearchByAmount(int userID, double min, double max) {
        int n = 0;
        String query = "select count(*) "
                + "from Debtors "
                + "where userID = " + userID + " and totalAmount >= " + min + " and totalAmount <= " + max;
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
            pre.setInt(15, debt.getDebtorID());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public int addDebtRepayment(Debt_Details deptR) {
        int n = 0;
        String sql = "INSERT INTO IS1704_ISP391_G2_1.Debt_repayments "
                + "(id, debtID, amount, createdDate, createdBy, isDelete, deletedAt, deletedBy, description, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, deptR.getDeptRepayId());
            pre.setInt(2, deptR.getDeptId());
            pre.setDouble(3, deptR.getAmount());
            pre.setTimestamp(4, deptR.getCreatedDate());
            pre.setString(5, deptR.getCreateBy());
            pre.setInt(6, deptR.getIsDelete());
            pre.setTimestamp(7, deptR.getDeleteAt());
            pre.setString(8, deptR.getDeleteBy());
            pre.setString(9, deptR.getDesciption());
            pre.setInt(10, deptR.getStatus());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public ArrayList<Debtors> searchByName(int index, int userID, String keyword) {
        ArrayList<Debtors> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debtors\n"
                    + "where userID = " + userID + " and ( partnerName like '%" + keyword + "%' )"
                    + " ORDER BY createdDate DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debtors(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return listDebts;
    }

    public ArrayList<Debtors> searchByAmount(int index, int userID, double min, double max) {
        ArrayList<Debtors> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debtors\n"
                    + "where userID = " + userID + " and totalAmount >= " + min + " and totalAmount <= " + max
                    + " ORDER BY createdDate DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debtors(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return listDebts;
    }

    public ArrayList<Debtors> sortByPartnerNameAsc(int index, int userID) {
        ArrayList<Debtors> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID
                    + " ORDER BY partnerName ASC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debtors(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return listDebts;
    }

    public ArrayList<Debtors> sortByPartnerNameDesc(int index, int userID) {
        ArrayList<Debtors> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts"
                    + "where userID = " + userID
                    + " ORDER BY partnerName DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debtors(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return listDebts;
    }

    public ArrayList<Debtors> sortByTotalAmountDesc(int index, int userID) {
        ArrayList<Debtors> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID
                    + " ORDER BY totalAmount DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debtors(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return listDebts;
    }

    public ArrayList<Debtors> sortByTotalAmountAsc(int index, int userID) {
        ArrayList<Debtors> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID
                    + " ORDER BY totalAmount ASC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debtors(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return listDebts;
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
