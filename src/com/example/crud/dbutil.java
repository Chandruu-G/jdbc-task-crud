package com.example.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbutil {
    private static final String username="root";
    private static final String password="Chandru@4477";
    private static final String Url="jdbc:mysql://localhost:3306/";


    public static Connection getConnectionToServer() throws SQLException {
        return DriverManager.getConnection(Url,username,password);
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(Url+inpututil.getDbName(),username,password);
    }

    public static void close(AutoCloseable resource){
        if(resource != null){
            try {
                resource.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

}