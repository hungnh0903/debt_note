/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Users;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import until.HashPass;

/**
 *
 * @author PC
 */
public class DAOUser {

    private DBContext db;

    public DAOUser() {
        db = DBContext.getInstance();
    }

    public Vector<Users> getUsers() {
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

    public Users login(String user, String pass) {
        try {

            String sql = "select * from Users "
                    + "where userName = ? and password = ? and isDelete = 0";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ps.setString(1, user);
            ps.setString(2, pass);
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
    
        public Users checkUser(String user) {
        try {
            String sql = "select * from Users "
                    + "where isDelete = 1 and userName =?";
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

    public Users getUser(String sql) {
        Users user = null;
        try {
            Statement state = db.getConnection().createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = state.executeQuery(sql);

            while (rs.next()) {
                int userId = rs.getInt(1);
                String fullName = rs.getString(2);
                String userName = rs.getString(3);
                String password = rs.getString(4);
                String address = rs.getString(5);
                String phone = rs.getString(6);
                String email = rs.getString(7);
                int isAdmin = rs.getInt(8);
                Timestamp createdAt = rs.getTimestamp(9);
                Timestamp updatedAt = rs.getTimestamp(10);
                String createdBy = rs.getString(11);
                int isDelete = rs.getInt(12);
                Timestamp deletedAt = rs.getTimestamp(13);
                String deletedBy = rs.getString(14);

                user = new Users(userId, fullName, userName, password, address, phone, email,
                        isAdmin, createdAt, updatedAt, createdBy, isDelete, deletedAt, deletedBy);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return user;
    }
    
        public Users getInfoUser(String username) {
        Users userinfo = new Users();
        String query = "SELECT fullName, userName, address, phone, email "
                + " FROM users"
                + " WHERE `userName` = '" + username + "'";
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String fullName = rs.getString("fullName");
                String userName = rs.getString("userName");
                String address = rs.getString("address");
                String phone = rs.getString("phone");
                String email = rs.getString("email");
                userinfo = new Users(fullName, userName, address, phone, email);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return userinfo;
    }

    public int resetPassword(String newPassword, int userId) {
        int n = 0;
        String sql = "UPDATE Users "
                + "   SET password = '" + newPassword + "' "
                + "   WHERE id = " + userId;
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
    
    public Users selectUserByUserId (int id) {
        String sql = "SELECT * FROM IS1704_ISP391_G2_1.Users WHERE id = " + id;
        DaoSignUp daoSignUp = new DaoSignUp();
        Vector<Users> user = daoSignUp.getUsersInfo(sql);
        if (user.isEmpty()) {
            return null;
        } else {
            return user.get(0);
        }
    }

    public Users selectUserByUserName(String userName) {
        String sql = "SELECT * FROM IS1704_ISP391_G2_1.Users WHERE userName = '" + userName + "'";
        DaoSignUp daoSignUp = new DaoSignUp();
        Vector<Users> user = daoSignUp.getUsersInfo(sql);
        if (user.isEmpty()) {
            return null;
        } else {
            return user.get(0);
        }
    }

    public int updateUser(String fullname, String address, String phone, int userId) {
        int n = 0;
        String sql = "UPDATE Users "
                + "   SET fullName = '" + fullname + "' "
                + "   ,address = '" + address + "' "
                + "   ,phone = '" + phone + "' "
                + "   WHERE id = " + userId;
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
    
    public int deleteUser(String userName){
        int n =0;
        String sql = "UPDATE Users SET isDelete = 1 WHERE userName LIKE '" + userName + "' ";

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

    public ArrayList<Users> searchUser(String name, String userName) {
        ArrayList<Users> list = new ArrayList<>();
        String sql = "select * from Users WHERE isDelete = 0 and userName LIKE '%" + name + "%' AND userName != '" + userName + "'";
        try {

            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Users(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getString(6), rs.getString(7), rs.getInt(8), rs.getTimestamp(9),
                        rs.getTimestamp(10), rs.getString(11), rs.getInt(12), rs.getTimestamp(13), rs.getString(14)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOUser.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }
        return list;
    }
    
    public Vector<Users> getUsersInfo(String sql) {
        Vector<Users> vector = new Vector<>();
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery(sql);

            while (rs.next()) {
                vector.add(new Users(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getString(6), rs.getString(7), rs.getInt(8), rs.getTimestamp(9),
                        rs.getTimestamp(10), rs.getString(11), rs.getInt(12), rs.getTimestamp(13), rs.getString(14)));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        finally {
            db.closeConnection();
        }
        return vector;
    }

    public static void main(String[] args) {
        DAOUser dao = new DAOUser();
//        ArrayList<Users> vector = dao.searchUser("ung","hungnh");
//        for (Users o : vector) {
//            System.out.println(o);
//        }
//        int n = dao.resetPassword(HashPass.toSHA1("1234"), 12);
//        System.out.println(n);

//        Users userDebtor = dao.getUser("SELECT * FROM Users WHERE id = 12");
//        System.out.println(userDebtor);
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("nhap: ");
        int n = sc.nextInt();
        System.out.println(n);
    }
}
