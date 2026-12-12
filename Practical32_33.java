package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical32_33 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.print("Enter MySQL Password: ");
            String password = sc.nextLine();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/",
                "root", password
            );

            Statement stmt = con.createStatement();

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS college");
            stmt.executeUpdate("USE college");

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Student (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), marks DOUBLE)"
            );

            // INSERT
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            int rows = stmt.executeUpdate(
                "INSERT INTO Student VALUES (" + id +
                ", '" + name.replace("'", "''") + "', " + marks + ")"
            );

            System.out.println("Rows Inserted: " + rows);

            // UPDATE
            System.out.print("\nEnter ID to Update: ");
            int updateId = sc.nextInt();

            System.out.print("Enter New Marks: ");
            double newMarks = sc.nextDouble();

            rows = stmt.executeUpdate(
                "UPDATE Student SET marks = " + newMarks +
                " WHERE id = " + updateId
            );

            System.out.println("Rows Updated: " + rows);

            // SELECT
            ResultSet rs = stmt.executeQuery(
                "SELECT * FROM Student"
            );

            System.out.println("\nStudent Records:");
            System.out.println("ID\tName\tMarks");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getDouble("marks")
                );
            }

            rs.close();

            // DELETE
            System.out.print("\nEnter ID to Delete: ");
            int deleteId = sc.nextInt();

            rows = stmt.executeUpdate(
                "DELETE FROM Student WHERE id = " + deleteId
            );

            System.out.println("Rows Deleted: " + rows);

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}