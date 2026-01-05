/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import database.DBConnection;
import model.DepartmentItem;
import javax.swing.table.DefaultTableModel;

public class DepartmentDAO {

    public static List<DepartmentItem> getDepartments() {
    List<DepartmentItem> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT id, dept_name FROM department";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new DepartmentItem(
                rs.getInt("id"),
                rs.getString("dept_name")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
    }
    
    public static int getNextDepartmentId() {
        int nextId = 1;
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT IFNULL(MAX(id), 0) + 1 AS next_id FROM department";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nextId = rs.getInt("next_id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nextId;
    }
    
    public static void addDepartment(int id, String name) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO department(id, dept_name) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void loadDepartmentTable(DefaultTableModel model) {
        model.setRowCount(0); // clear table

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT id, dept_name FROM department";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("dept_name")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteDepartments(int[] ids) throws SQLException {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM department WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);

        for (int id : ids) {
            ps.setInt(1, id);
            ps.addBatch();
        }

        ps.executeBatch();
    }

}

