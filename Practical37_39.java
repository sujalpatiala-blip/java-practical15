package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical37_39 {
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

            int choice;

            do {
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Search by ID");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1: {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO Student VALUES (?, ?, ?)"
                        );

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setDouble(3, marks);

                        try {
                            ps.executeUpdate();
                            System.out.println("Student Added Successfully!");
                        } catch (SQLIntegrityConstraintViolationException e) {
                            System.out.println("Student ID already exists!");
                        }

                        ps.close();
                        break;
                    }

                    case 2: {
                        Statement stmt = con.createStatement();

                        ResultSet rs = stmt.executeQuery(
                            "SELECT * FROM Student"
                        );

                        System.out.println("ID\tName\tMarks");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getDouble("marks")
                            );
                        }

                        rs.close();
                        stmt.close();
                        break;
                    }

                    case 3: {
                        System.out.print("Enter ID to Search: ");
                        int id = sc.nextInt();

                        PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM Student WHERE id = ?"
                        );

                        ps.setInt(1, id);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("ID: " + rs.getInt("id"));
                            System.out.println("Name: " + rs.getString("name"));
                            System.out.println("Marks: " + rs.getDouble("marks"));
                        } else {
                            System.out.println("Student Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 4: {
                        System.out.print("Enter ID to Update: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double marks = sc.nextDouble();

                        PreparedStatement ps = con.prepareStatement(
                            "UPDATE Student SET name = ?, marks = ? WHERE id = ?"
                        );

                        ps.setString(1, name);
                        ps.setDouble(2, marks);
                        ps.setInt(3, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Student Updated Successfully!");
                        } else {
                            System.out.println("Student Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    case 5: {
                        System.out.print("Enter ID to Delete: ");
                        int id = sc.nextInt();

                        PreparedStatement ps = con.prepareStatement(
                            "DELETE FROM Student WHERE id = ?"
                        );

                        ps.setInt(1, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Student Deleted Successfully!");
                        } else {
                            System.out.println("Student Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    case 6:
                        System.out.println("Program Exited Successfully!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}