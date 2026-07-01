package com.example.crud;

import java.util.List;

public interface service {
    void createDatabase(String DbName);
    void createTable();
    void insertData(student student);
    void updateData(String regNo,String name);
    void delete(String regNo);
    List<student> findAllData();

}