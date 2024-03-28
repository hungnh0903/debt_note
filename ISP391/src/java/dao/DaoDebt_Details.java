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
import java.util.Vector;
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

    public ArrayList<Debt_Details> selectDebt(int debtorID) {
        ArrayList<Debt_Details> list = new ArrayList();
        String query = "SELECT id, type, amount, createdDate, description , isConfirm"
                + " FROM debt_detail"
                + " WHERE debtorID = " + debtorID;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int type = rs.getInt("type");
                double amount = rs.getDouble("amount");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String description = rs.getString("description");
                int isConfirm = rs.getInt("isConfirm");
                list.add(new Debt_Details(id, amount, description, createdDate, type, isConfirm));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return list;
    }

    public Debt_Details chooseDebt(int debtID) {
        Debt_Details dd = new Debt_Details();
        String query = "SELECT id, type, amount, createdDate, description, isConfirm "
                + " FROM debt_detail"
                + " WHERE id = " + debtID;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int type = rs.getInt("type");
                double amount = rs.getDouble("amount");
                Timestamp createdDate = rs.getTimestamp("createdDate");
                String description = rs.getString("description");
                int isConfirm = rs.getInt("isConfirm");
                dd = new Debt_Details(id, amount, description, createdDate, type, isConfirm);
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
                + " WHERE id = ? AND isConfirm = 1 ";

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
        String sql = "select * from debt_detail where debtorID = ? ";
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
        if ((sortAmount == null || sortAmount.isEmpty()) && (sortCreateDate == null || sortCreateDate.isEmpty())) {
            sql += " ORDER BY id DESC";
        } else if (sortAmount != null && !sortAmount.isEmpty()) {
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
        } else if ((sortAmount != null && !sortAmount.isEmpty()) && (sortCreateDate != null && !sortCreateDate.isEmpty())) {
            switch (sortAmount) {
                case "sortByAmountAsc":
                    if (sortCreateDate.equals("sortByCreateDateAsc")) {
                        sql += " ORDER BY createdDate ASC, amount ASC";
                    } else if (sortCreateDate.equals("sortByCreateDateDesc")) {
                        sql += " ORDER BY createdDate DESC, amount ASC";
                    }
                    break;
                case "sortByAmountDesc":
                    if (sortCreateDate.equals("sortByCreateDateAsc")) {
                        sql += " ORDER BY createdDate ASC, amount DESC";
                    } else if (sortCreateDate.equals("sortByCreateDateDesc")) {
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
                historyList.add(new Debt_Details(rs.getInt("id"), rs.getInt("debtorID"), rs.getDouble("amount"),
                        rs.getString("description"), rs.getTimestamp("createdDate"), rs.getString("createdBy"),
                        rs.getInt("isDelete"), rs.getString("deletedBy"), rs.getTimestamp("deletedAt"),
                        rs.getInt("type"), rs.getInt("isConfirm"), rs.getString("fileName"), rs.getString("path")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return historyList;
    }

    public int totalDebtDetailAfterFilter(int deptID, String sortStatus, String sortAmount, String sortCreateDate) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM debt_detail WHERE debtorID = ? ";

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
        } else if ((sortAmount != null && !sortAmount.isEmpty()) && (sortCreateDate != null && !sortCreateDate.isEmpty())) {
            switch (sortAmount) {
                case "sortByAmountAsc":
                    if (sortCreateDate.equals("sortByCreateDateAsc")) {
                        sql += " ORDER BY createdDate ASC, amount ASC";
                    } else if (sortCreateDate.equals("sortByCreateDateDesc")) {
                        sql += " ORDER BY createdDate DESC, amount ASC";
                    }
                    break;
                case "sortByAmountDesc":
                    if (sortCreateDate.equals("sortByCreateDateAsc")) {
                        sql += " ORDER BY createdDate ASC, amount DESC";
                    } else if (sortCreateDate.equals("sortByCreateDateDesc")) {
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

    public Vector<Debt_Details> getAllDebtDetail(String sql) {
        Vector<Debt_Details> vector = new Vector<>();
        try {
            Statement state = db.getConnection().createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = state.executeQuery(sql);

            while (rs.next()) {

                vector.add(new Debt_Details(rs.getInt("id"), rs.getInt("debtorID"), rs.getDouble("amount"),
                        rs.getString("description"), rs.getTimestamp("createdDate"), rs.getString("createdBy"),
                        rs.getInt("isDelete"), rs.getString("deletedBy"), rs.getTimestamp("deletedAt"),
                        rs.getInt("type"), rs.getInt("isConfirm"), rs.getString("fileName"), rs.getString("path")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return vector;
    }

    public Debt_Details selectDebtDetailIdAndDate(int id, Timestamp date) {
        long dateTmp = date.getTime() - 1000;
        date = new Timestamp(dateTmp);
        String sql = "select * from is1704_isp391_g2_1.debt_detail\n"
                + " where debtorID = " + id + " and createdDate >= '" + date + "' "
                + "ORDER BY id DESC\n"
                + "LIMIT 1";
        Vector<Debt_Details> debtDetailList = getAllDebtDetail(sql);
        if (debtDetailList.isEmpty()) {
            return null;
        } else {
            System.out.println(debtDetailList.get(0).getDeptId());
            System.out.println(debtDetailList.get(0).getCreatedDate());
            return debtDetailList.get(0);
        }
    }

    public Debt_Details findDebtDetailByID(int id) {
        String sql = "SELECT * FROM is1704_isp391_g2_1.debt_detail \n"
                + " WHERE id = " + id;
        Vector<Debt_Details> detail = getAllDebtDetail(sql);
        if (detail.isEmpty()) {
            return null;
        } else {
            return detail.get(0);
        }
    }

    public void updateConfirmDebtDetail(int id) {
        try {
            // Cập nhật trạng thái là 1
            String updateSql = "UPDATE debt_detail set isConfirm = 1 where id = ?";

            PreparedStatement updateStmt = db.getConnection().prepareStatement(updateSql);
            updateStmt.setInt(1, id);
            updateStmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
    }

    public static void main(String[] args) {
        DaoDebt_Details dao = new DaoDebt_Details();
//        ArrayList<Debt_Details> list = dao.sortHistoryList(1, 62, "Debit", "", "sortByCreateDateDesc");
//        for (Debt_Details debt_Details : list) {
//            System.out.println(debt_Details);
//        }
//        System.out.println(dao.totalDebtDetailAfterFilter(62, "Credit", null, null));
        Debt_Details dd = dao.findDebtDetailByID(194);
        System.out.println(dd);
    }
}
