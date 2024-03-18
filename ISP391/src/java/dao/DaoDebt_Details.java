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

    public static void main(String[] args) {
        DaoDebt_Details dao = new DaoDebt_Details();
//        int listSearch = dao.totalDebtDetail(13);
//        System.out.println(listSearch);

//        ArrayList<Debt_Details> list = dao.selectDebt(62);
//        for (Debt_Details dd : list) {
//            System.out.println(dd);
//        }
        Debt_Details debtR = new Debt_Details(0, 62, 19302003, "tung tra tien hung", null, null, 0, null, null, 0, 0, "name", "tung");
        int n = dao.addDebtRepayment(debtR);
        System.out.println(n);
    }
}
