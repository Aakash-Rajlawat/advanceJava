package in.studySessions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class batch {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/employee";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";

    static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        Statement stmt = con.createStatement();
        stmt.addBatch("Insert into employeeInfo(employeeName) value (\"Naruto\");");
        stmt.addBatch("Insert into employeeInfo(employeeName) value (\"Sasuke\");");
        stmt.addBatch("Insert into employeeInfo(employeeName) value (\"Itachi\");");

        int[] count = stmt.executeBatch();

        for (int i: count){
            System.out.println(i);
        };

        con.close();
        System.out.println("Execution complete!!!");
    }


}
