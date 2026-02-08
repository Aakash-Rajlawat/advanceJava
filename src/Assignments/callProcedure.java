package Assignments;

import java.sql.*;
import java.util.Scanner;

public class callProcedure {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String procedure = "CALL getmobileInfo()";
    private static final String inProcedure = "CALL getMobilePriceById(?)";

    static void main(String[] args) throws SQLException {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the id of the mobile you want::");
        int mobileId = s.nextInt();


        Connection con = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);

//        CallableStatement cstmt = con.prepareCall(procedure);
//        ResultSet rs = cstmt.executeQuery();
//
//        while (rs.next()) {
//            System.out.println(rs.getInt(1) + "--" + rs.getString(2) + "--" + rs.getDouble(3));
//        }

        //callable
        CallableStatement Idcstmt = con.prepareCall(inProcedure);
        Idcstmt.setInt(1,mobileId);

        ResultSet rsId = Idcstmt.executeQuery();


        while (rsId.next()) {
            System.out.println(rsId.getInt(1) + "--" + rsId.getString(2) + "--" + rsId.getDouble(3));
        }


        con.close();

    }


}
