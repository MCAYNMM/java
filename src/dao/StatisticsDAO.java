/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.DBConnection;
import java.sql.*;

public class StatisticsDAO {

    public static int getTotalTeacher() {
        String sql = "SELECT COUNT(*) FROM teacher";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static double getTotalSalary() {
        String sql = "SELECT SUM(base_salary + allowance) FROM salary";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getDouble(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static String getTopTeacher() {
        String sql = """
            SELECT t.teacher_name, (s.base_salary + s.allowance) AS total
            FROM salary s
            JOIN teacher t ON s.teacher_id = t.id
            ORDER BY total DESC
            LIMIT 1
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getString("teacher_name")
                        + " (" + rs.getDouble("total") + ")";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "N/A";
    }

    public static String getTopDepartment() {
        String sql = """
            SELECT d.dept_name, COUNT(*) AS total
            FROM teacher t
            JOIN department d ON t.dept_id = d.id
            GROUP BY d.id
            ORDER BY total DESC
            LIMIT 1
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getString("dept_name")
                        + " (" + rs.getInt("total") + ")";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "N/A";
    }
    
    public static int getTotalDepartment() {
        String sql = "SELECT COUNT(*) FROM department";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}

