package com.example.crud;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            service service = new serviceimpl();

            while(true) {
                System.out.println("Welcome to the CRUD API");
                System.out.println("1.create Database");
                System.out.println("2.create table");
                System.out.println("3.insert date");
                System.out.println("4.update date");
                System.out.println("5.delete data");
                System.out.println("6.retrieve data");
                System.out.println("7.Exit");
                System.out.println("Enter your choice : ");

                int choice = sc.nextInt();
                sc.nextLine();
                student student=new student();
                switch (choice) {
                    case 1:
                        System.out.println("Enter the name of Database");
                        String db = inpututil.createDB(sc);
                        service.createDatabase(db);
                        break;
                    case 2:
                        System.out.println("Table is created");
                        service.createTable();
                        break;
                    case 3:
                        service.insertData(student);
                        break;
                    case 4:
                        student studentToUpdate=inpututil.update();
                        service.updateData(studentToUpdate.getName(),studentToUpdate.getRegNo());
                        break;
                    case 5:
                        student studentToDelete=inpututil.delete();
                        service.delete(studentToDelete.getRegNo());
                        break;
                    case 6:
                        System.out.println(service.findAllData());
                        break;
                    case 7:
                        System.out.println("Exiting code !!!");
                        return;
                    default:
                        System.out.println("Invalid choice");
                        break;
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}