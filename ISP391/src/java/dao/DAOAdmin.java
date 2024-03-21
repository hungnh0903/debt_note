/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Debtors;
import entity.Feedback;
import entity.Users;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author PC
 */
public class DAOAdmin {

    private DBContext db;

    public DAOAdmin() {
        db = DBContext.getInstance();
    }

    public Vector<Users> viewUsers() {
        Vector<Users> vector = new Vector<>();
        try {

            String sql = "select * from Users";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                vector.add(new Users(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getString(6), rs.getString(7), rs.getInt(8), rs.getTimestamp(9),
                        rs.getTimestamp(10), rs.getString(11), rs.getInt(12), rs.getTimestamp(13), rs.getString(14)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return vector;
    }

    public int totalUser(String user) {
        int n = 0;
        String query = "SELECT COUNT(*) FROM Users where userName like '%" + user + "%' ";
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

    public int updateAdmin(String fullname, String userName, String address, String phone, int isAdmin) {
        int n = 0;
        String sql = "UPDATE Users "
                + "SET fullName = '" + fullname + "', "
                + "address = '" + address + "', "
                + "phone = '" + phone + "', "
                + "isAdmin = '" + isAdmin + "' "
                + "WHERE userName = '" + userName + "'";
        try {
            Statement state = db.getConnection().createStatement();
            n = state.executeUpdate(sql);
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return n;
    }

    public void updateIsDeleteAndDeleteBy(String admin, String userName) {
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        String sql = "UPDATE Users SET isAdmin = 0, isDelete = 1, deletedBy = ? , deletedAt = ? WHERE userName = ?";
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ps.setString(1, admin);
            ps.setTimestamp(2, timestamp);
            ps.setString(3, userName);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
    }

    public Users checkAdmin(String user) {
        try {
            String sql = "select * from Users "
                    + "where isAdmin = 1 and userName =?";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ps.setString(1, user);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                return new Users(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getString(6), rs.getString(7), rs.getInt(8), rs.getTimestamp(9),
                        rs.getTimestamp(10), rs.getString(11), rs.getInt(12), rs.getTimestamp(13), rs.getString(14));
            }

        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return null;
    }

    public Vector<Users> searchUser(String user, int index) {
        Vector<Users> vector = new Vector<>();
        try {
            String sql = "select * from Users "
                    + "where `userName` like ?"
                    + " LIMIT ?, 10";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ps.setString(1, "%" + user + "%");
            ps.setInt(2, (index - 1) * 10);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                vector.add(new Users(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getString(6), rs.getString(7), rs.getInt(8), rs.getTimestamp(9),
                        rs.getTimestamp(10), rs.getString(11), rs.getInt(12), rs.getTimestamp(13), rs.getString(14)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return vector;
    }

    public void reviveAccount(String userName) {
        String sql = "UPDATE Users SET isDelete = 0, deletedBy = null , deletedAt = null WHERE userName = ?";
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ps.setString(1, userName);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
    }

    public int totalFeedback() {
        int n = 0;
        String query = "SELECT COUNT(*) FROM feedback";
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

    public ArrayList<Feedback> viewFeedback(int index) {
        ArrayList<Feedback> list = new ArrayList();
        String sql = "select id, description, createdAt, userID from feedback LIMIT ?, 10";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, (index - 1) * 10);
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                int fid = rs.getInt("id");
                String description = rs.getString("description");
                Timestamp createdAt = rs.getTimestamp("createdAt");
                int uid = rs.getInt("userID");
                list.add(new Feedback(fid, description, createdAt, uid));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return list;
    }

    public int sendFeedback(String text, int uid) {
        int n = 0;
        String sql = "insert into feedback ( description, isDelete, userID) values (?,0,?);";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setString(1, text);
            pre.setInt(2, uid);
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        System.out.println(sql);
        return n;
    }

    public static void main(String[] args) {
        DAOAdmin dao = new DAOAdmin();
//        ArrayList<Feedback> list = dao.viewFeedback();
//        for (Feedback fb : list) {
//            System.out.println(fb);
//        }

        int n = dao.totalFeedback();
        System.out.println(n);

        System.out.println("Total users: " + dao.totalUser("a"));
        Vector<Users> list = dao.searchUser("a", 2);
        for (Users users : list) {
            System.out.println(users);
        }
    }
}
