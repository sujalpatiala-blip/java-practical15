package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class ConnectionTest {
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

            System.out.println("Connected Successfully!");
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}