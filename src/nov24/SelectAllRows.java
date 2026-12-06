package nov24;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectAllRows {

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/demo";// DB name demo
		String un = "root";
		String pass = "Admin@123";
		Connection conn = DriverManager.getConnection(url, un, pass);
		System.out.println("connection establish successfully");
		String query = "select * from demo1";//  name ,
		Statement st = conn.createStatement();//
		ResultSet rs = st.executeQuery(query); //select query
		
		while(rs.next())//
		{
			System.out.println(rs.getInt("id")+" "+rs.getString("name")+" "+rs.getString("address"));
		}
		
	}
		
}
