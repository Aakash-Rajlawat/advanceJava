/*
* read employee and employee address data from keyboard and insert into
* database table (note :  employee data should be inserted into employee table and address data
* should be inserted into employee address table)
* */




package Assignments;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class transactionManagement {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/employee";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String empInfoQuery= "Insert into employeeInfo(id,name,salary) Values(?,?,?)";
    private static final String empAddressInfoQuery = "Insert into emp_address(id,city,state,country) Values(?,?,?,?);";

    public static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection(dbUrl,dbUsername,dbPassword);



        // By default, con is autoCommit
        //Atomicity : All or NONE
        System.out.println("Enter employee id , name and salary:");
        Scanner s = new Scanner(System.in);
        int id = s.nextInt();
        String name = s.next();
        int salary = s.nextInt();



        PreparedStatement empInfoPstmt = con.prepareStatement(empInfoQuery);
        con.setAutoCommit(false);
        try {

            empInfoPstmt.setInt(1,id);
            empInfoPstmt.setString(2,name);
            empInfoPstmt.setInt(3,salary);

            empInfoPstmt.executeUpdate();

            System.out.println("\nEnter employee address info city,state,country:");
            String city = s.next();
            String state = s.next();
            String country = s.next();

            PreparedStatement addressPstmt = con.prepareStatement(empAddressInfoQuery);

            addressPstmt.setInt(1,id);
            addressPstmt.setString(2,city);
            addressPstmt.setString(3,state);
            addressPstmt.setString(4,country);


            addressPstmt.executeUpdate();
            con.commit();
        } catch (Exception e) {
            System.out.println("Database is rolled back.");
           con.rollback();
        }



        System.out.println("Execution complete");

        con.close();

    }


}
