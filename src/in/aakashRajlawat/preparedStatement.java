package in.aakashRajlawat;


import java.sql.*;

public class preparedStatement


{
    private static final String dbUrl = "jdbc:mysql://localhost:3306/clz";
    private static final String dbUser = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String prepared_InsertSql_Query = "INSERT INTO students VALUES(?,?,?)";
    private static final String deleteSqlQuery = "DELETE FROM students WHERE id=6";
    private static final String selectSqlQuery = "SELECT * FROM students";
    static void main(String[] args) throws ClassNotFoundException, SQLException {

        //Load the driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        //get database connection
        Connection con = DriverManager.getConnection(dbUrl,dbUser,dbPassword);

        PreparedStatement preparedStatement = con.prepareStatement(prepared_InsertSql_Query);

        preparedStatement.setInt(1,7);
        preparedStatement.setString(2,"Alok");
        preparedStatement.setInt(3,20);

        int rowCount = preparedStatement.executeUpdate();
        System.out.println("Rows affected : " + rowCount);

        //statement creation

        //execution of select query









        con.close();

    }


}
