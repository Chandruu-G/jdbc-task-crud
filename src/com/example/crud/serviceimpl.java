package com.example.crud;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class serviceimpl implements service {

    @Override
    public void createDatabase(String dbName) {
        try (Connection con = dbutil.getConnectionToServer()) {

            String sql = "CREATE DATABASE IF NOT EXISTS " + dbName;
            Statement statement = con.createStatement();
            int result = statement.executeUpdate(sql);
            System.out.println("Database created successfully: " + dbName);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void createTable() {
        try(Connection con=dbutil.getConnection()){
            String sql="CREATE TABLE IF NOT EXISTS student (\n" +
                    "  `id` INT NOT NULL,\n" +
                    "  `regno` VARCHAR(45) NOT NULL,\n" +
                    "  `name` VARCHAR(45) NULL,\n" +
                    "  `dept` VARCHAR(45) NULL,\n" +
                    "  PRIMARY KEY (`regno`));";
            Statement statement = con.createStatement();
            statement.executeUpdate(sql);
            System.out.println("Table created successfully");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }


    @Override
    public void insertData(student student) {
        try(Connection con=dbutil.getConnection()){
            String sql="insert into student(id,regno,name,dept) values (?,?,?,?)";
            inpututil.insert(student);
            PreparedStatement statement=con.prepareStatement(sql);
            statement.setInt(1,student.getId());
            statement.setString(2,student.getRegNo());
            statement.setString(3,student.getName());
            statement.setString(4,student.getDept());
            int rowAffected=statement.executeUpdate();
            if(rowAffected>0){
                System.out.println("Inserted");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void updateData(String name, String regNo) {
        try(Connection con=dbutil.getConnection()) {
            String sql="update student set name=? where regno=?";
            PreparedStatement statement=con.prepareStatement(sql);
            statement.setString(1,name);
            statement.setString(2,regNo);
            int rowAffected=statement.executeUpdate();
            if(rowAffected>0){
                System.out.println("updated");
            }else {
                System.out.println("reg not found");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(String regNo) {
        try(Connection con=dbutil.getConnection()){
            String sql ="delete from student where regno=?";
            PreparedStatement statement=con.prepareStatement(sql);
            statement.setString(1,regNo);
            int rowAffected=statement.executeUpdate();
            if(rowAffected>0){
                System.out.println("deleted..");
            }else {
                System.out.println("reg not found");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<student> findAllData() {
        List<student> list=new ArrayList<>();
        try(Connection con=dbutil.getConnection()){
            String sql="select * from student";
            PreparedStatement statement= con.prepareStatement(sql);
            ResultSet rs=statement.executeQuery(sql);
            while (rs.next()){
                student student=new student();
                student.setId(rs.getInt("id"));
                student.setRegNo(rs.getString("regno"));
                student.setName(rs.getString("name"));
                student.setDept(rs.getString("dept"));

                list.add(student);

            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return list;
    }
}