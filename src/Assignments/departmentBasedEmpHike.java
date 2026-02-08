/*
Assignment : Develop a JDBC application to increase employee
salary based on department and ask for department and hike percentage for each department from keyboard and
then update salary which given percentage
*/


package Assignments;


import java.sql.*;
import java.util.Scanner;

public class departmentBasedEmpHike {

    private static final String dbURl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPwd = "D@ttebayo619";
    private static final String selectQuery = "SELECT * FROM EMPLOYEE";
    private static final String updateQuery = "UPDATE EMPLOYEE SET EMP_SALARY = EMP_SALARY+(EMP_SALARY*?)/100 WHERE EMP_DEPT=?";
    static long start = System.nanoTime();

    static void main(String[] args) throws SQLException {
 

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Employee Department and Hike");
        String requiredDepartment = s.next();
        int hike = s.nextInt();


        Connection con = DriverManager.getConnection(dbURl, dbUsername, dbPwd);

        Statement stmt = con.createStatement();
        ResultSet rsBefore = stmt.executeQuery(selectQuery);
        System.out.println("Before Update :\n");
        while (rsBefore.next()) {
            System.out.println(rsBefore.getInt(1) + " || " + rsBefore.getString(2) + " || " + rsBefore.getInt(3) + " || " + rsBefore.getString(4) + " || " + rsBefore.getString(5) + " || " + rsBefore.getString(6));

        }

        PreparedStatement pstmt = con.prepareStatement(updateQuery);
        pstmt.setInt(1, hike);
        pstmt.setString(2,requiredDepartment );


        System.out.println("====================================================================");
        pstmt.executeUpdate();
        ResultSet rsAfter = stmt.executeQuery(selectQuery);

        System.out.println("After Update:");
        while (rsAfter.next()) {
            System.out.println(rsAfter.getInt(1) + " || " + rsAfter.getString(2) + " || " + rsAfter.getInt(3) + " || " + rsAfter.getString(4) + " || " + rsAfter.getString(5) + " || " + rsAfter.getString(6));

        }


        con.close();

        long end = System.nanoTime();
        System.out.println("Time taken: " + (end - start) + " ns");
    }

}
