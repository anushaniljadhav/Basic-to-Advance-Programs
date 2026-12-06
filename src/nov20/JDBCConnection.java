package nov20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnection {

	public static void main(String[] args) throws SQLException{
		
		String url = "jdbc:mysql://localhost:3306/demo";//DB name demo
		String un  ="root";
		String pass ="Admin@123";
		//Connection con = DriverManager.getConnection(url, un, pass);
		Connection conn = DriverManager.getConnection(url, un, pass);
		System.out.println("connection establish successfully");
		String query = "Insert into demo1 values(99,'ram','navi mumbai'),";
		Statement st = conn.createStatement();//
		int row = st.executeUpdate(query);// DML i u D
		if(row == 1)
		{
			System.out.println("record inserted successfully");
		}else
		    System.out.println("not inserted ");
	}
}




	







