package in.studySessions;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionFactory {

    private static final String dbUrl = "jdbc:mysql://localhost:3306/employee";
    private static final String dbUsername = "root";
    private static final String dbPassword = "D@ttebayo619";
    private static final String query = "Insert into emp_address(id , city , state,country) \n" +
            "Values\n" +
            "(103,\"Land\",\"Berlin\",\"Germany\"); ";
    static void main(String[] args) throws SQLException {

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(dbUrl);
        config.setUsername(dbUsername);
        config.setPassword(dbPassword);

        config.setMaximumPoolSize(15);
        config.setMinimumIdle(5);

        HikariDataSource datasource = new HikariDataSource(config);

        Connection con1 = datasource.getConnection();

        Statement stmt = con1.createStatement();

        int rowsEffected = stmt.executeUpdate(query);

        System.out.println(con1);


    }
}
