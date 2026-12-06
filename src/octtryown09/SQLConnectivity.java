package octtryown09;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SQLConnectivity {

	public static void main(String[] args) throws Exception {
	//Class.forName("com.mysql.cj.jdbc.Driver");
		
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Demo","root","Admin@123");
	Statement st =con.createStatement();
	String query = "INSERT INTO `demo1`VALUES ('35', 'Raj', 'Indore');";
	int row = st.executeUpdate(query);	
	System.out.println(row+" inserted successfully");
	}
}