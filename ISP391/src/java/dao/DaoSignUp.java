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
import java.util.Vector;

/**
 *
 * @author QUYNH TRANG
 */
public class DaoSignUp extends DAOUser {

    private DBContext db;

    public DaoSignUp() {
        db = DBContext.getInstance();
    }

    public int insertUsers(Users users) {
        int n = 0;
        String sql = "INSERT INTO `IS1704_ISP391_G2_1`.`Users`\n"
                + "(`userId`, `fullName`, `userName`, `password`, `address`, `phone`, `email`, "
                + "`isAdmin`, `createdAt`, `updatedAt`, `createdBy`, `isDelete`, `deletedAt`, `deletedBy`)\n"
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = db.getConnection().prepareStatement(sql);
            pre.setInt(1, users.getUid());
            pre.setString(2, users.getFullName());
            pre.setString(3, users.getUserName());
            pre.setString(4, users.getPassword());
            pre.setString(5, users.getAddress());
            pre.setString(6, users.getPhone());
            pre.setString(7, users.getEmail());
            pre.setInt(8, users.getIsAdmin());
            pre.setTimestamp(9, users.getCreatedDate());
            pre.setTimestamp(10, users.getUpdateAt());
            pre.setString(11, users.getCreateBy());
            pre.setInt(12, users.getIsDelete());
            pre.setTimestamp(13, users.getDeleteAt());
            pre.setString(14, users.getDeleteBy());
            n = pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
//        finally {
//            db.closeConnection();
//        }
        System.out.println(sql);
        return n;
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
//        finally {
//            db.closeConnection();
//        }
        return vector;
    }

    public Users getUserName(String userName) {
        Vector<Users> vec = getUsersInfo("SELECT * FROM Users WHERE userName = '" + userName + "'");
        if (vec.isEmpty()) {
            return null;
        } else {
            return vec.get(0);
        }
    }

    public static void main(String[] args) {
        DaoSignUp daoSignup = new DaoSignUp();
        int n = 0;
        Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
        n = daoSignup.insertUsers(new Users(0, " Joan", "joan", "joan123", "columbia", "0142463487", "micha@gmail.com",
                0, currentTimestamp, null, "admin", 0, null, ""));
        if (n > 0) {
            System.out.println("insertted");
        }
    }
}
