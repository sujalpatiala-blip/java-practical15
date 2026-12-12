package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical34_36 {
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

            // INSERT using PreparedStatement

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Student VALUES (?, ?, ?)"
            );

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, marks);

            System.out.println("Rows Inserted: " + ps.executeUpdate());
            ps.close();

            // SEARCH using PreparedStatement

            System.out.print("\nEnter ID to Search: ");
            int searchId = sc.nextInt();

            ps = con.prepareStatement(
                "SELECT * FROM Student WHERE id = ?"
            );

            ps.setInt(1, searchId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Student Found:");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Marks: " + rs.getDouble("marks"));
            } else {
                System.out.println("Student Not Found");
            }

            rs.close();
            ps.close();

            // UPDATE using PreparedStatement

            System.out.print("\nEnter ID to Update: ");
            int updateId = sc.nextInt();

            System.out.print("Enter New Marks: ");
            double newMarks = sc.nextDouble();

            ps = con.prepareStatement(
                "UPDATE Student SET marks = ? WHERE id = ?"
            );

            ps.setDouble(1, newMarks);
            ps.setInt(2, updateId);

            System.out.println("Rows Updated: " + ps.executeUpdate());

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}