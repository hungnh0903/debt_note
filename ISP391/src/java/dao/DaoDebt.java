/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Debt;
import entity.Debt_Repayment;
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
        String query = "SELECT COUNT(*) FROM Debts WHERE userID = " + userID;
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
        String query = "SELECT COUNT(*) FROM Debts WHERE userID = " + userID + " and ( partnerName like '%" + keyword + "%' )";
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
    
    public int totalDebtSearchByAmount(int userID, double min, double max ) {
        int n = 0;
        String query = "select count(*)"
                    + "from Debts\n"
                    + "where userID = " + userID + " and totalAmount >= "+ min +" and totalAmount <= "+max;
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
                + " LIMIT ?, 5;";
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ps.setInt(1, (index - 1) * 5);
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
    
    public int addDebt(Debt debt) {
        int n = 0;
        String sql = "INSERT INTO IS1704_ISP391_G2_1.Debts "
                + "(id, userID, partnerName, partnerType, partnerAddress, partnerPhone, partnerEmail, totalAmount, "
                + " createdDate, createdBy, isDelete, deletedAt, deletedBy, description, dueDate) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, debt.getDeptId());
            pre.setInt(2, debt.getUid());
            pre.setString(3, debt.getPartnerName());
            pre.setInt(4, debt.getPartnerType());
            pre.setString(5, debt.getPartnerAddress());
            pre.setString(6, debt.getPartnerPhone());
            pre.setString(7, debt.getPartnerEmail());
            pre.setDouble(8, debt.getTotalAmount());
            pre.setTimestamp(9, debt.getCreatedDate());
            pre.setString(10, debt.getCreateBy());
            pre.setInt(11, debt.getIsDelete());
            pre.setTimestamp(12, debt.getDeleteAt());
            pre.setString(13, debt.getDeleteBy());
            pre.setString(14, debt.getDescription());
            pre.setTimestamp(15, debt.getDueDate());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }
    
    public int addDebtRepayment(Debt_Repayment deptR){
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
        }
        finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public ArrayList<Debt> searchByName(int index, int userID, String keyword) {
        ArrayList<Debt> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID + " and ( partnerName like '%" + keyword + "%' )"
                    + " ORDER BY createdDate DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debt(rs.getInt(1),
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
    
    
    public ArrayList<Debt> searchByAmount(int index, int userID, double min, double max ) {
        ArrayList<Debt> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID + " and totalAmount >= "+ min +" and totalAmount <= "+max
                    + " ORDER BY createdDate DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debt(rs.getInt(1),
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
    
    

    public ArrayList<Debt> sortByPartnerNameAsc(int index, int userID) {
        ArrayList<Debt> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID
                    + " ORDER BY partnerName ASC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debt(rs.getInt(1),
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

    public ArrayList<Debt> sortByPartnerNameDesc(int index, int userID) {
        ArrayList<Debt> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID
                    + " ORDER BY partnerName DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debt(rs.getInt(1),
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


    public ArrayList<Debt> sortByTotalAmountDesc(int index, int userID) {
        ArrayList<Debt> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID
                    + " ORDER BY totalAmount DESC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debt(rs.getInt(1),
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

    public ArrayList<Debt> sortByTotalAmountAsc(int index, int userID) {
        ArrayList<Debt> listDebts = new ArrayList<>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where userID = " + userID
                    + " ORDER BY totalAmount ASC"
                    + " LIMIT " + (index - 1) * 5 + ", 5;";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listDebts.add(new Debt(rs.getInt(1),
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

    public static void main(String[] args) {
        DaoDebt dao = new DaoDebt();
        ArrayList<Debt> listSearch = dao.searchByAmount(1, 3, 10000, 20000);
        for (Debt debt : listSearch) {
            System.out.println(debt);
        }

        int n = dao.totalDebtSearchByAmount(3,10000,20000);
        System.out.println("total debt found:"+ n);
        
    }

}
