package Assignments;

import java.sql.*;

public class callProcedure {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String procedure = "CALL getmobileInfo()";

    static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        CallableStatement cstmt = con.prepareCall(procedure);

        ResultSet rs = cstmt.executeQuery();

        while(rs.next()){
            System.out.println(rs.getInt(1) +"--"+ rs.getString(2) +"--"+ rs.getDouble(3));
        }

        con.close();

    }


}
