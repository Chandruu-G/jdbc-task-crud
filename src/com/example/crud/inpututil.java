package com.example.crud;

import java.util.Scanner;

public class inpututil {

    private static String dbName;

    static Scanner sc =new Scanner(System.in);
    public static String createDB(Scanner sc) {
        dbName = sc.next();
        return dbName;
    }

    public static String getDbName() {
        return dbName;
    }

    public static void setDbName(String dbName) {
        inpututil.dbName = dbName;
    }

    public static void insert(student student) {
        System.out.println("enter Id: ");
        student.setId(sc.nextInt());
        sc.nextLine();
        System.out.println("Enter Regno: ");
        student.setRegNo(sc.nextLine());
        System.out.println("Enter the Name: ");
        student.setName(sc.nextLine());
        System.out.println("Enter the Dept: ");
        student.setDept(sc.nextLine());
    }

    public static student update(){
        student student=new student();
        System.out.println("Enter the new name");
        student.setName(sc.nextLine());
        System.out.println("Enter the regNo");
        student.setRegNo(sc.nextLine());
        return student;
    }

    public static student delete(){
        student student=new student();
        System.out.println("Enter the regNO");
        student.setRegNo(sc.nextLine());
        return student;
    }
}