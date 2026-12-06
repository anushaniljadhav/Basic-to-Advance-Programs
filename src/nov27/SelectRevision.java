package nov27;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectRevision {

	public static void main(String[] args) throws SQLException {//select all
		String url = "jdbc:mysql://localhost:3306/nirmaan";// DB name demo
		String un = "root";
		String pass = "Admin@123";
		Connection conn = DriverManager.getConnection(url, un, pass);
		System.out.println("connection establish successfully");
		Statement st = conn.createStatement();
		String query="Select * from college";
		ResultSet rs = st.executeQuery(query);
		while(rs.next())
		{
			System.out.println(rs.getInt("id")+" "+ rs.getString("name")+" "+rs.getString("city")+" "+rs.getInt("capacity")+" "+rs.getString("university_name"));
		}
	}
}