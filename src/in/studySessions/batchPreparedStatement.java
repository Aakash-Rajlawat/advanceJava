package in.studySessions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class batchPreparedStatement
{
    private static final String dbUrl = "jdbc:mysql://localhost:3306/employee";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String Query = "insert into employeeInfo(employeeName) values (?)";

    static void main (String[] args) throws SQLException {
        Connection con = DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        PreparedStatement pstmt = con.prepareStatement(Query);

        pstmt.setString(1,"Tanjiro");
        pstmt.addBatch();

        pstmt.setString(1,"Shinobu");
        pstmt.addBatch();

        pstmt.setString(1,"Kokoshibu");
        pstmt.addBatch();

        int count [] = pstmt.executeBatch();

        System.out.println("Rows effected are " + count.length);

        con.close();

    }

}
