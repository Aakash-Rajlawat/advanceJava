package in.aakashRajlawat;

import java.sql.*;

public class bidirectionalCursor
{

    private static final String dbUrl = "jdbc:mysql://localhost:3306/clz";
    private static final String dbUser = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String insertSql_Query = "INSERT INTO students VALUES(6,'Arjun',21)";
    private static final String deleteSqlQuery = "DELETE FROM students WHERE id=6";
    private static final String selectSqlQuery = "SELECT * FROM students";
    static void main(String[] args) throws ClassNotFoundException, SQLException {

        //Load the driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        //get database connection
        Connection con = DriverManager.getConnection(dbUrl,dbUser,dbPassword);

        //statement creation
        Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE , ResultSet.CONCUR_UPDATABLE);

        //execution of select query
        ResultSet rs = stmt.executeQuery(selectSqlQuery);

        System.out.println(rs);

        rs.absolute(2);
        rs.updateDouble("age" , 25);
        rs.updateRow();
        System.out.println(rs.getInt("id"));
        System.out.println(rs.getString("name"));
        System.out.println(rs.getInt("age"));

        System.out.println("========================");

        rs.previous();
        System.out.println(rs.getInt("id"));
        System.out.println(rs.getString("name"));
        System.out.println(rs.getInt("age"));


        ResultSetMetaData metaData = rs.getMetaData();
        System.out.println("Column Count :" + metaData.getColumnCount());
        for (int i = 1; i <= metaData.getColumnCount(); i++) {
            String columnName = metaData.getColumnName(i);
            System.out.println("Column Names is :\n" + columnName);
        }



        con.close();

    }

}
