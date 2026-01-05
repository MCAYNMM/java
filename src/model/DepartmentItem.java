/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class DepartmentItem {
    private int id;
    private String name;

    public DepartmentItem(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    // Quan trọng: để combo chỉ hiển thị name
    @Override
    public String toString(){
        return name;
    }
}

