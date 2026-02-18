
// Insert Image into database table



package Assignments;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.*;
import java.util.Scanner;

public class insertImage {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/employee";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String query = "insert into employeeInfo(employeeName,employeeImage) values (?,?); ";



    static void main(String[] args) throws SQLException, FileNotFoundException {
        Connection con = DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        System.out.println("Enter the name and Image location :");
        Scanner s = new Scanner(System.in);
        String userName = s.next();
        String userImage = s.next();

        FileInputStream fis = new FileInputStream(userImage);

        PreparedStatement pstmt = con.prepareStatement(query);
        pstmt.setString(1 , userName);
        pstmt.setBinaryStream(2,fis);

        pstmt.executeUpdate();

        System.out.println("Data Updated!!!");

        con.close();

    }


}
