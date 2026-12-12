package jdbcpracticals;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name
                + ", Marks: " + marks;
    }

	public static Student fromCsv(String line) {
		// TODO Auto-generated method stub
		return null;
	}
}

public class Practical40_42 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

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

            // Retrieve records and create objects
            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                double marks = rs.getDouble("marks");

                Student s = new Student(id, name, marks);

                students.add(s);
            }

            // Display ArrayList
            System.out.println("\nStudent Records:");

            for (Student s : students) {
                System.out.println(s);
            }

            System.out.println("\nTotal Students: " 
                    + students.size());

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}