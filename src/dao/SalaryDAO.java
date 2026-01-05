/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import javax.swing.table.DefaultTableModel;
import database.DBConnection;
/**
 *
 * @author Admin
 */

public class SalaryDAO {

    public static void loadSalaryTable(DefaultTableModel model) {
        model.setRowCount(0);

        String sql = """
            SELECT 
                t.id,
                t.teacher_name,
                COALESCE(s.base_salary, 0) AS base_salary,
                COALESCE(s.allowance, 0) AS allowance
            FROM teacher t
            LEFT JOIN salary s ON s.teacher_id = t.id
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                double base = rs.getDouble("base_salary");
                double allowance = rs.getDouble("allowance");
                double total = base + allowance;

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("teacher_name"),
                    base,
                    allowance,
                    total
                });
            }

        } catch (Exception e) {
            System.out.println("Load Salary Error: " + e.getMessage());
        }
    }
    public static void upsertSalary(int teacherId, double base, double allowance) {
        String checkSql = "SELECT COUNT(*) FROM salary WHERE teacher_id = ?";
        String insertSql = "INSERT INTO salary(teacher_id, base_salary, allowance) VALUES (?,?,?)";
        String updateSql = "UPDATE salary SET base_salary=?, allowance=? WHERE teacher_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psCheck = con.prepareStatement(checkSql)) {

            psCheck.setInt(1, teacherId);
            ResultSet rs = psCheck.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                // 🔄 UPDATE
                try (PreparedStatement psUpdate = con.prepareStatement(updateSql)) {
                    psUpdate.setDouble(1, base);
                    psUpdate.setDouble(2, allowance);
                    psUpdate.setInt(3, teacherId);
                    psUpdate.executeUpdate();
                }
            } else {
                // ➕ INSERT
                try (PreparedStatement psInsert = con.prepareStatement(insertSql)) {
                    psInsert.setInt(1, teacherId);
                    psInsert.setDouble(2, base);
                    psInsert.setDouble(3, allowance);
                    psInsert.executeUpdate();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
