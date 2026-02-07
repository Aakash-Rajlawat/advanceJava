package Assignments;
/*
 * Hiking the salary from the database side
 *
 * */

import java.sql.*;

import java.util.Scanner;

public class singleShotEmployeeHike {
    private static final String dbURl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPwd = "D@ttebayo619";
    private static final String selectQuery = "SELECT * FROM EMPLOYEE";
    private static final String updateQuery = "UPDATE EMPLOYEE SET EMP_SALARY =EMP_SALARY+(EMP_SALARY*?)/100 ";

    static void main(String[] args) throws SQLException {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter the hike:");

        int hike = s.nextInt();


        Connection con = DriverManager.getConnection(dbURl, dbUsername, dbPwd);

        Statement stmt = con.createStatement();

        PreparedStatement pUpdateStmt = con.prepareStatement(updateQuery);


        ResultSet rs = stmt.executeQuery(selectQuery);
        System.out.println("Database Before Hike ::\n");
        while (rs.next()) {

            System.out.println(rs.getInt(1) + " || " + rs.getString(2) + " || " + rs.getInt(3) + " || " + rs.getString(4) + " || " + rs.getString(5) + " || " + rs.getString(6));
        }
        pUpdateStmt.setInt(1, hike);
        pUpdateStmt.executeUpdate();

        System.out.println("====================================");

        ResultSet rsAfterUpdate = stmt.executeQuery(selectQuery);


        System.out.println("Database After Hike ::\n");

        while (rsAfterUpdate.next()) {

            System.out.println(rsAfterUpdate.getInt(1) + " || " + rsAfterUpdate.getString(2) + " || " + rsAfterUpdate.getInt(3) + " || " + rsAfterUpdate.getString(4) + " || " + rsAfterUpdate.getString(5) + " || " + rsAfterUpdate.getString(6));
        }


        con.close();
    }


}