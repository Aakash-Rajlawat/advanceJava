
/*
* Take hike from the keyboard and update salary
* */

package Assignments;

import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class employeeHike {
    private static final String dbURl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPwd = "D@ttebayo619";
    private static final String selectQuery = "SELECT * FROM EMPLOYEE";
    private static final String updateQuery = "UPDATE EMPLOYEE SET EMP_SALARY = ? WHERE EMP_ID = ?";

    static void main(String[] args) throws SQLException  {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter the employee id and hike:");
        int empId = s.nextInt();
        int hike = s.nextInt();


        Connection con = DriverManager.getConnection(dbURl, dbUsername , dbPwd);

        Statement stmt = con.createStatement();

        PreparedStatement pUpdateStmt = con.prepareStatement(updateQuery);



        ResultSet rs = stmt.executeQuery(selectQuery);




        while(rs.next()){

            int currentSalary = rs.getInt("EMP_SALARY");
            int updatedSalary = currentSalary + (currentSalary*hike)/100;
            pUpdateStmt.setInt(1,updatedSalary);
            pUpdateStmt.setInt(2,empId);

            pUpdateStmt.executeUpdate();


        }

        System.out.println("Update Completed!!!");


        con.close();
    }


}
