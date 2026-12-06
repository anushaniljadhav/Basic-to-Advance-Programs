package nov24;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertUserInput {

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/demo";// DB name demo
		String un = "root";
		String pass = "Admin@123";
		Connection conn = DriverManager.getConnection(url, un, pass);
		System.out.println("connection establish successfully");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter Id");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("enter name:");
		String name = sc.nextLine();
		System.out.println("enter Address");
		String address = sc.nextLine();
		String query = "Insert into demo1 values(?,?,?)";
		PreparedStatement ptst = conn.prepareStatement(query);
		ptst.setInt(1, id);
		ptst.setString(2, name);
        ptst.setString(3, address); 
		int row = ptst.executeUpdate();
		if (row > 0) {
			System.out.println("record inserted successfully");
		} else
			System.out.println("not inserted ");
	}
}