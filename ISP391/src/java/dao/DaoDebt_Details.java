/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Debt_Details;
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
 * @author User
 */
public class DaoDebt_Details {

    private DBContext db;

    public DaoDebt_Details() {
        db = DBContext.getInstance();
    }

    public int addDebtRepayment(Debt_Details deptR) {
        int n = 0;
        String sql = "INSERT INTO IS1704_ISP391_G2_1.debt_detail "
                + "(id, debtorID, amount, createdDate, createdBy, isDelete, deletedAt, deletedBy, description, type, isConfirm, fileName, path) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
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
            pre.setString(9, deptR.getDescription());
            pre.setInt(10, deptR.getStatus());
            pre.setInt(11, deptR.getIsConfirm());
            pre.setString(12, deptR.getFileName());
            pre.setString(13, deptR.getPath());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public int totalDebtDetail(int deptID) {
        int n = 0;
        String query = "SELECT COUNT(*) FROM debt_detail WHERE debtorID = " + deptID;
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

    public ArrayList<Debt_Details> selectDebt(int deptID) {
        ArrayList<Debt_Details> list = new ArrayList();
        String query = "SELECT id, type, amount, createdDate, description "
                + " FROM debt_detail"
                + " WHERE debtorID = " + deptID;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int type = rs.getInt("type");
                double amount = rs.getDouble("amount");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String description = rs.getString("description");
                list.add(new Debt_Details(id, amount, description, createdDate, type));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return list;
    }

    public Debt_Details chooseDebt(int deptID) {
        Debt_Details dd = new Debt_Details();
        String query = "SELECT id, type, amount, createdDate, description "
                + " FROM debt_detail"
                + " WHERE id = " + deptID;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int type = rs.getInt("type");
                double amount = rs.getDouble("amount");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String description = rs.getString("description");
                dd = new Debt_Details(id, amount, description, createdDate, type);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return dd;
    }

    public int calTotalAmount(int debtID, double amount) {
        int n = 0;
        String sql = "UPDATE Debtors "
                + " SET totalAmount = ? "
                + " WHERE id = ?";

        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setDouble(1, amount);
            pre.setInt(2, debtID);

            n = pre.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return n;
    }

    public ArrayList<Debt_Details> sortHistoryList(int index, int debtId, String sortStatus, String sortAmount, String sortCreateDate) {
        ArrayList<Debt_Details> historyList = new ArrayList<>();
        String sql = "select * from debt_detail where debtorID = ?";
        if (sortStatus != null && !sortStatus.isEmpty()) {
            switch (sortStatus) {
                case "Debit":
                    sql += " and type = 1";
                    break;
                case "Credit":
                    sql += " and type = 0";
                    break;
                default:
                    break;
            }
        }
        if (sortAmount != null && !sortAmount.isEmpty()) {
            switch (sortAmount) {
                case "sortByAmountAsc":
                    sql += " ORDER BY amount ASC";
                    break;
                case "sortByAmountDesc":
                    sql += " ORDER BY amount DESC";
                    break;
                default:
                    // Default sorting option
                    break;
            }
        } else if (sortCreateDate != null && !sortCreateDate.isEmpty()) {
            switch (sortCreateDate) {
                case "sortByCreateDateAsc":
                    sql += " ORDER BY createdDate ASC";
                    break;
                case "sortByCreateDateDesc":
                    sql += " ORDER BY createdDate DESC";
                    break;
                default:
                    // Default sorting option
                    break;
            }
        } else if((sortAmount != null && !sortAmount.isEmpty()) && (sortCreateDate != null && !sortCreateDate.isEmpty())){
            switch (sortAmount) {
                case "sortByAmountAsc":
                    if(sortCreateDate.equals("sortByCreateDateAsc")){
                        sql += " ORDER BY createdDate ASC, amount ASC";
                    }else if(sortCreateDate.equals("sortByCreateDateDesc")){
                        sql += " ORDER BY createdDate DESC, amount ASC";
                    }
                    break;
                case "sortByAmountDesc":
                    if(sortCreateDate.equals("sortByCreateDateAsc")){
                        sql += " ORDER BY createdDate ASC, amount DESC";
                    }else if(sortCreateDate.equals("sortByCreateDateDesc")){
                        sql += " ORDER BY createdDate DESC,amount DESC";
                    }
                    break;
                default:
                    // Default sorting option
                    break;
            }
            
        }
        sql += " LIMIT " + (index - 1) * 5 + ", 5";
        try ( PreparedStatement ps = db.getConnection().prepareStatement(sql)) {
            ps.setInt(1, debtId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                historyList.add(new Debt_Details(rs.getInt(1), rs.getInt(2), rs.getDouble(3),
                        rs.getTimestamp(4), rs.getString(5), rs.getInt(6), rs.getString(7), rs.getTimestamp(8), rs.getString(9), rs.getInt(10), rs.getInt(11)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return historyList;
    }

    public int totalDebtDetailAfterFilter(int deptID, String sortStatus, String sortAmount, String sortCreateDate) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM debt_detail WHERE debtorID = ?";

        if (sortStatus != null && !sortStatus.isEmpty()) {
            switch (sortStatus) {
                case "Debit":
                    sql += " and type = 1";
                    break;
                case "Credit":
                    sql += " and type = 0";
                    break;
                default:
                    break;
            }
        }
        if (sortAmount != null && !sortAmount.isEmpty()) {
            switch (sortAmount) {
                case "sortByAmountAsc":
                    sql += " ORDER BY amount ASC";
                    break;
                case "sortByAmountDesc":
                    sql += " ORDER BY amount DESC";
                    break;
                default:
                    // Default sorting option
                    break;
            }
        } else if (sortCreateDate != null && !sortCreateDate.isEmpty()) {
            switch (sortCreateDate) {
                case "sortByCreateDateAsc":
                    sql += " ORDER BY createdDate ASC";
                    break;
                case "sortByCreateDateDesc":
                    sql += " ORDER BY createdDate DESC";
                    break;
                default:
                    // Default sorting option
                    break;
            }
        } else if((sortAmount != null && !sortAmount.isEmpty()) && (sortCreateDate != null && !sortCreateDate.isEmpty())){
            switch (sortAmount) {
                case "sortByAmountAsc":
                    if(sortCreateDate.equals("sortByCreateDateAsc")){
                        sql += " ORDER BY createdDate ASC, amount ASC";
                    }else if(sortCreateDate.equals("sortByCreateDateDesc")){
                        sql += " ORDER BY createdDate DESC, amount ASC";
                    }
                    break;
                case "sortByAmountDesc":
                    if(sortCreateDate.equals("sortByCreateDateAsc")){
                        sql += " ORDER BY createdDate ASC, amount DESC";
                    }else if(sortCreateDate.equals("sortByCreateDateDesc")){
                        sql += " ORDER BY createdDate DESC,amount DESC";
                    }
                    break;
                default:
                    // Default sorting option
                    break;
            }
            
        }


        try {
            PreparedStatement statement = db.getConnection().prepareStatement(sql);
            statement.setInt(1, deptID);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return count;
    }

    public static void main(String[] args) {
        DaoDebt_Details dao = new DaoDebt_Details();
        ArrayList<Debt_Details> list = dao.sortHistoryList(1, 62, "Debit", "", "sortByCreateDateDesc");
        for (Debt_Details debt_Details : list) {
            System.out.println(debt_Details);
        }
        System.out.println(dao.totalDebtDetailAfterFilter(62, "Credit", null, null));
    }
}
