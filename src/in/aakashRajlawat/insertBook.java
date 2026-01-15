package in.aakashRajlawat;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class insertBook {


    private static final String dbUrl = "jdbc:mysql://localhost:3306/clz";
    private static final String dbUser = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String insertSql_Query = "INSERT INTO students VALUES(6,'Arjun',21)";
    private static final String deleteSqlQuery = "DELETE FROM students WHERE id=6";
    private static final String selectSqlQuery = "SELECT * FROM students";
    static void main(String[] args) throws Exception {

        //Step-1 : Load the driver
    Class.forName("com.mysql.cj.jdbc.Driver");    // To load the class into JVM memory
        //Step-2 : Get database connection
    Connection con = DriverManager.getConnection ( dbUrl , dbUser , dbPassword );
        System.out.println(con);

        //Step-3 : Create Statement
        Statement stmt = con.createStatement();

        //Step-4 : Execute Query using statement
        int rowsAffected = stmt.executeUpdate(deleteSqlQuery);

        //Step-5: Process Result

        System.out.println("The Number of rows affected are :: "+ rowsAffected );

        //step-6 : Close connection
        con.close();
    }
}