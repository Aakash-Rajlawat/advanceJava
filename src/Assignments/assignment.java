/*
 Assignment : Develop JDBC application to retrieve books which are having price less than given price.

=> Ask user to enter the price in keyboard, if user entered the price then we have to fetch books which are having price less than user given price and display to console

=> If user don't enter price then fetch all books and display to console
 */





package Assignments;

import java.sql.*;
import java.util.Scanner;


public class assignment
{

    private final static String dbUrl = "jdbc:mysql://localhost:3306/BOOKS";
    private final static String dbUserName ="root";
    private final static String dbPwd = "D@ttebayo619";
    private final static String Query ="SELECT * FROM BOOKS ";
    static void main(String[] args) throws ClassNotFoundException, SQLException {


        Connection con = DriverManager.getConnection(dbUrl , dbUserName ,dbPwd);


        Scanner s = new Scanner(System.in);
        System.out.println("Enter Book Price You Want:\n");
        int wantedPrice = s.nextInt();

        StringBuilder sql = new StringBuilder("SELECT * FROM bookPriceTable");

        if (wantedPrice>0) {
            sql.append(" WHERE price <= ?");

        }

        PreparedStatement pstmt = con.prepareStatement(sql.toString());
        if(wantedPrice>0){
            pstmt.setDouble(1,wantedPrice);
        }

        ResultSet rs = pstmt.executeQuery();

        while(rs.next()){
            System.out.println(rs.getInt(1)+ rs.getString(2)+rs.getInt(3));
        }

        con.close();


    }

}
