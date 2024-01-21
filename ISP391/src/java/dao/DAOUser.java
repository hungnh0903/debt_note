/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Users;
import java.sql.PreparedStatement;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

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
        }
        return vector;
    }

    public Users login(String user, String pass) {
        try {

            String sql = "select * from Users "
                    + "where `userName` = ? and `password` = ?";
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
        } 
      

        return null;
    }

    public static void main(String[] args) {
        DAOUser dao = new DAOUser();
//        Vector<Users> vector = dao.getUsers();
//        for (Users o : vector) {
//            System.out.println(o);
//        }
    Users a = dao.login("chann","123");
    if (a == null){
            System.out.println("nooo");
        } else {
            System.out.println("yesss");
        }
    }
}
