/*
*  Procedure With In and Out.
* */





package Assignments;


import java.lang.reflect.Type;
import java.sql.*;
import java.util.Scanner;


public class getMobileNameByPrice {

    private static final String dbUrl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String PROCEDURE = "CALL getNameByPrice(?,?);";

    static void main(String[] args) throws SQLException {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your budget to buy mobile ::");
        int userBudget = s.nextInt();


        Connection con = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);

        CallableStatement cstmt = con.prepareCall(PROCEDURE);

        cstmt.setInt(1 ,userBudget);
        cstmt.registerOutParameter(2, Types.VARCHAR);

        ResultSet rs = cstmt.executeQuery();

        while(rs.next()){
            System.out.println(rs.getString(1));
        }

        con.close();

    }


}
