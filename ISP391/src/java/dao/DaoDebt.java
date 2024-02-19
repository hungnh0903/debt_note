/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Dept;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Admin
 */
public class DaoDebt{

    private DBContext db;

    public DaoDebt() {
        db = DBContext.getInstance();
    }

    public Vector<Dept> getAllDebts() {
        Vector<Dept> vector = new Vector<Dept>();
        try {
            String sql = "select * from Debts";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                vector.add(new Dept(rs.getInt(1),
                        rs.getInt(2), rs.getString(3), rs.getInt(4), rs.getString(5),
                        rs.getString(6), rs.getString(7), rs.getDouble(8), rs.getTimestamp(9),
                        rs.getString(10), rs.getInt(11), rs.getTimestamp(12), rs.getString(13), rs.getString(14)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return vector;
    }

    public Vector<Dept> search(String keyword) {
        Vector<Dept> vector = new Vector<Dept>();
        try {
            String sql = "select id, partnerName, partnerAddress, partnerPhone, partnerEmail, totalAmount, createdDate\n"
                    + "from Debts\n"
                    + "where partnerName like '%" + keyword + "%' or totalAmount like '%" + keyword + "%' or createdDate like '%" + keyword + "%'";
                   // +" or partnerAddress like'%" + keyword + "%'" + " or partnerPhone like'%" + keyword + "%'"+" or partnerEmail like'%" + keyword + "%'";
            PreparedStatement ps = db.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                vector.add(new Dept(rs.getInt(1),
                        rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
                        rs.getDouble(6), rs.getTimestamp(7)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoDebt.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            db.closeConnection();
        }

        return vector;
    }

    public static void main(String[] args) {
        DaoDebt dao = new DaoDebt();
        Vector<Dept> vector = dao.search("5000");
        for (Dept dept : vector) {
            System.out.println(dept);
        }
    }

}
