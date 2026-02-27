/*
Develop JDBC application to read employee ID from keyboard and retrieve employee data along with address.
(Employees information is in employee in employeeInfo table and employees address data is in employeeAddress table)
 */


package Assignments;

import java.sql.*;
import java.util.Scanner;

public class dataAlongAddress {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/employee";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String query ="select * from employeeInfo e, emp_address a where e.id=a.id and e.id=?";


    static void main(String[] args) throws SQLException {

       Connection con = DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        Scanner s =new Scanner(System.in);
        System.out.println("\nEnter the id of the employee whose info you want:");
        int id = s.nextInt();

        PreparedStatement pstmt = con.prepareStatement(query);
        pstmt.setInt(1,id);


        ResultSet rs = pstmt.executeQuery();

       while(rs.next()){
           System.out.println(rs.getInt(1)+"||"+rs.getString(2)+"||"+rs.getInt(3)+"||"+
                   rs.getInt(4)+"||"+rs.getString(5)+"||"+rs.getString(6)+"||"+
                   rs.getString(7));
       }

       con.close();


    }
}
