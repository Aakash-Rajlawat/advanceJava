/*
 Assignment : Develop JDBC application to retrieve mobiles which are having price less than given price.

=> Ask user to enter the price in keyboard, if user entered the price then we have to fetch mobiles which are having price less than user given price and display to console

=> If user don't enter price then fetch all mobile and display to console
 */




package Assignments;

import java.sql.*;
import java.util.Scanner;

public class mobile {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String query = "SELECT * FROM mobileInfo ";
    static void main(String[] args) throws SQLException {
        Connection con = DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        Scanner s = new Scanner(System.in);
        System.out.println("Enter your budget for the phone:");
        Double usersBudget = s.nextDouble();


        
        StringBuilder sql = new StringBuilder(query);




        if (usersBudget>0){
            sql.append(" WHERE mobilePrice < ?");

        };
        PreparedStatement pstmt = con.prepareStatement(sql.toString());
        if(usersBudget>0){
            pstmt.setDouble(1,usersBudget);


        }
        ResultSet rs = pstmt.executeQuery();

        while(rs.next()){
            System.out.println(rs.getInt(1) +"--"+ rs.getString(2) +"--"+ rs.getDouble(3));
        }

        con.close();
    }


}
