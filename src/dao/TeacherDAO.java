/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
package dao;


import database.DBConnection;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class TeacherDAO {

    public static void loadTeacherTable(DefaultTableModel model) {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT id, teacher_name, gender, dob, phone, email, address, photo_path FROM teacher");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("teacher_name"),
                    rs.getString("gender"),
                    rs.getString("dob"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getString("photo_path") 
                });
            }
        } catch (Exception e) {
            System.out.println("Load Error: " + e);
        }
    }

public static void addTeacher(
    int id,              // ID do người dùng cung cấp
    String name,
    String gender,
    java.util.Date dob,
    String phone,
    String email,
    String address,
    int deptId,
    String image
) {
    try {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO teacher(id, teacher_name, gender, dob, phone, email, address, dept_id, photo_path) VALUES (?,?,?,?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);          // ID thủ công
        ps.setString(2, name);
        ps.setString(3, gender);
        ps.setDate(4, new java.sql.Date(dob.getTime()));
        ps.setString(5, phone);
        ps.setString(6, email);
        ps.setString(7, address);
        ps.setInt(8, deptId);
        ps.setString(9, image);

        ps.executeUpdate();
    } catch (Exception e) {
        System.out.println("Insert Error: " + e);
    }
}

    
    public static int getNextTeacherId() {
        int nextId = 1; // mặc định 1 nếu chưa có teacher nào
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT MAX(id) AS max_id FROM teacher");
            if (rs.next()) {
                nextId = rs.getInt("max_id") + 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nextId;
    }
    
    public static void updateTeacher(
    int id,
    String name,
    String gender,
    java.util.Date dob,
    String phone,
    String email,
    String address,
    int deptId,
    String image
    )
    {
        try 
        {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE teacher SET teacher_name=?, gender=?, dob=?, phone=?, email=?, address=?, dept_id=?, photo_path=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setDate(3, new java.sql.Date(dob.getTime()));
            ps.setString(4, phone);
            ps.setString(5, email);
            ps.setString(6, address);
            ps.setInt(7, deptId);
            ps.setString(8, image);
            ps.setInt(9, id);

            ps.executeUpdate();
        } 
        catch (Exception e) 
        {
            System.out.println("Update Error: " + e);
        }
    }

    public static void deleteTeachers(int[] ids) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM teacher WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            for(int id : ids) {
                ps.setInt(1, id);
                ps.addBatch(); // thêm vào batch để xóa nhiều
            }
            ps.executeBatch();
        } catch (Exception e) {
            System.out.println("Delete Error: " + e);
        }
    }
    
    public static boolean existsID(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT id FROM teacher WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // true nếu ID tồn tại
        } catch (Exception e) {
            e.printStackTrace();
            return true; // nếu lỗi thì coi như ID đã tồn tại để an toàn
        }
    }

    public static void searchTeacherTable(DefaultTableModel model, String keyword) {
        model.setRowCount(0); // xóa dữ liệu cũ
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT id, teacher_name, gender, dob, phone, email, address, dept_id, photo_path " +
                         "FROM teacher WHERE teacher_name LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%"); // tìm tên chứa keyword
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("teacher_name"),
                    rs.getString("gender"),
                    rs.getDate("dob"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getInt("dept_id"),
                    rs.getString("photo_path")
                });
            }
        } catch(Exception e) {
            System.out.println("Search Error: " + e);
        }
    }
    
    public static void loadTeacherWithDept(DefaultTableModel model) {
        model.setRowCount(0);

        try {
            Connection con = DBConnection.getConnection();
            String sql = """
                SELECT t.id, t.teacher_name, t.gender, t.dob, t.email, d.dept_name
                FROM teacher t
                JOIN department d ON t.dept_id = d.id
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("teacher_name"),
                    rs.getString("dob"),
                    rs.getString("gender"),
                    rs.getString("email"),
                    rs.getString("dept_name")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void updateTeacherDepartment(int teacherId, int deptId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE teacher SET dept_id = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, deptId);
            ps.setInt(2, teacherId);

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
