/*
    //JDBC application to search through the employees using WORK_LOCATION , EMP_DEPT , EMP_GENDER

* ==============================================================================

EMP_ID		EMP_NAME	EMP_SALARY  	EMP_DEPT	EMP_GENDER    WORK_LOCATION

1		 John		  35000.00		 Security			Male			Hyd

2			Smith		 45000.00		 HR				Male			Chennai

3		Rose		 32000.00		Admin			FeMale			 Pune

=================================================================================

 //Just a demo table real sql table is on sql

WORK_LOCATION  :  HYD

EMP_DEPT :  HR

EMP_GENDER :  Male*/


/*
*
CREATE TABLE EMPLOYEE (
	EMP_ID INT PRIMARY KEY,
	EMP_NAME VARCHAR(100),
	EMP_SALARY INT,
	EMP_DEPT VARCHAR(100),
	EMP_GENDER VARCHAR(10),
	WORK_LOCATION VARCHAR(100)
);

INSERT INTO EMPLOYEE VALUES (1, 'John', 15000.00, 'Admin', 'Male', 'Hyd');
INSERT INTO EMPLOYEE VALUES (2, 'Smith', 16000.00, 'HR', 'Male', 'Delhi');
INSERT INTO EMPLOYEE VALUES (3, 'Anil', 7000.00, 'Security', 'Male', 'Hyd');
INSERT INTO EMPLOYEE VALUES (4, 'Rose', 12000.00, 'HR', 'FeMale', 'Hyd');
INSERT INTO EMPLOYEE VALUES (5, 'Cathy', 16000.00, 'Sales', 'FeMale', 'Delhi');

*
* */


package Assignments;


import java.sql.*;
import java.util.Scanner;

public class employee {
    private static final String dbURl = "jdbc:mysql://localhost:3306/mobile";
    private static final String dbUsername = "root";
    private static final String dbPwd = "D@ttebayo619";
    private static final String query = "SELECT * FROM EMPLOYEE WHERE 1=1";


    static void main(String[] args) throws SQLException , ClassNotFoundException {

        Connection con = DriverManager.getConnection(dbURl, dbUsername, dbPwd);

        Scanner s = new Scanner(System.in);

        System.out.println("Enter the employee work location:");
        String workLocation = s.next();

        System.out.println("Enter the department:");
        String department = s.next();

        System.out.println("Enter the Gender of the employee:");
        String gender = s.next();

        StringBuilder sql = new StringBuilder(query);

        if(workLocation != null && !workLocation.equals("null")){
            sql.append(" AND WORK_LOCATION = ?");
        };

        if (department != null && !department.equals("null")){
            sql.append(" AND EMP_DEPT = ?");
        };

        if (gender != null && !gender.equals("null")){
            sql.append(" AND EMP_GENDER = ?");
        }

        PreparedStatement pstmt = con.prepareStatement(sql.toString());

        int index =1;

        if(workLocation != null && !workLocation.equals("null"))
        {
            pstmt.setString( index,workLocation);
            index++;
        }

        if (department != null && !department.equals("null")){
            pstmt.setString(index,department);
            index++;
        }

        if(gender != null && !gender.equals("null")){
            pstmt.setString(index,gender);

        }


        ResultSet rs = pstmt.executeQuery();

        while(rs.next()){
            System.out.println(rs.getInt(1) + "--" + rs.getString(2) + "--" + rs.getInt(3) + "--" + rs.getString(4) + "--" + rs.getString(5) + "--" + rs.getString(6));
        };

        con.close();
    }


}
