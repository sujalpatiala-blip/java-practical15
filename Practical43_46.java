package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical43_46 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.print("Enter MySQL Password: ");
            String password = sc.nextLine();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root", password
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                "SELECT * FROM Student"
            );

            // ResultSetMetaData
            ResultSetMetaData rsmd = rs.getMetaData();

            int count = rsmd.getColumnCount();

            System.out.println("\n--- ResultSetMetaData ---");

            System.out.println("Total Columns: " + count);
            System.out.println("Table Name: " + rsmd.getTableName(1));

            for (int i = 1; i <= count; i++) {

                System.out.println("\nColumn Number: " + i);
                System.out.println("Column Name: " 
                        + rsmd.getColumnName(i));
                System.out.println("Column Type: " 
                        + rsmd.getColumnTypeName(i));
                System.out.println("Table Name: " 
                        + rsmd.getTableName(i));
            }

            // DatabaseMetaData
            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("\n--- DatabaseMetaData ---");

            System.out.println("Database Product Name: " 
                    + dbmd.getDatabaseProductName());

            System.out.println("Database Version: " 
                    + dbmd.getDatabaseProductVersion());

            System.out.println("JDBC Driver Name: " 
                    + dbmd.getDriverName());

            System.out.println("JDBC Driver Version: " 
                    + dbmd.getDriverVersion());

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}