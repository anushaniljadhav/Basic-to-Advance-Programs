package nov18;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBCConnection {

	public static void main(String[] args) throws Exception{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url = "jdbc:mysql://localhost:3306/Book";
		String usernm="root";	
	    String Pass ="Admin@123";
		Connection con = DriverManager.getConnection(url,usernm,Pass);
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter name");
		String name = sc.nextLine();
		System.out.println("Enter role");
		String role = sc.nextLine();
		String str = "insert into employee (id,name,role) values(?,?,?)";
		PreparedStatement ptst = con.prepareStatement(str);
		ptst.setInt(1, id);
		ptst.setString(2, name);
		ptst.setString(3, role);
       int rows = ptst.executeUpdate();
       if(rows > 0) {
		System.out.println("Data inserted successfully ");
       }else
    	   System.out.println("not inserted data");
	}
}