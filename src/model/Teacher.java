/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Teacher {
    private int id;
    private String name;
    private String gender;
    private String dob;
    private String phone;
    private String email;
    private String address;
    private int deptId;
    private String photoPath;

    public Teacher(){}

    public Teacher(int id, String name, String gender, String dob,
                   String phone, String email, String address,
                   int deptId, String photoPath) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.dob = dob;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.deptId = deptId;
        this.photoPath = photoPath;
    }

    // Getter Setter
}
