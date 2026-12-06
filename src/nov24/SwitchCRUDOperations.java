package nov24;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class SwitchCRUDOperations {

	public static Statement getDBConnectionCRUD() throws SQLException{
		String url = "jdbc:mysql://localhost:3306/demo";
		String un = "root";
		String pass = "Admin@123";
		Connection conn = DriverManager.getConnection(url, un, pass);
		Statement st = conn.createStatement();//
		return st;
	}
	
	public static void main(String[] args) throws SQLException {

		System.out.println("1 .Insert Record \n 2. Update Record \n 3. Delete Record \n 4. Fetch Record \n 5. Exit");
		Scanner sc = new Scanner(System.in);
		int ch = sc.nextInt();
		switch (ch) {
		case 1://insert
			
			String query = "Insert into demo1 values(8083,'ram','navi mumbai'),(8093,'ram','navi mumbai')"
					+ "(8094,'ram','navi mumbai'),(8095,'ram','navi mumbai'),(8096,'ram','navi mumbai'),(8097,'ram','navi mumbai')";
			int row = getDBConnectionCRUD().executeUpdate(query);// DML i u D
			if (row > 0) {
				System.out.println("record inserted successfully");
			} else
				System.out.println("not inserted ");
			break;
			
		case 2://update 
			String query1 = "Update demo1 set name ='Anush', address = 'pune' where id=8080";
			int row1 = getDBConnectionCRUD().executeUpdate(query1);
			if (row1 > 0) {
				System.out.println("record Updated successfully");
			} else
				System.out.println("not inserted ");
			break;
			
		case 3:
		
			String query2 = "DELETE FROM demo1 WHERE id = 8082";
			int row2 = getDBConnectionCRUD().executeUpdate(query2);
			if (row2 > 0) {
				System.out.println("record inserted successfully");
			} else
				System.out.println("not inserted ");
			break;
			
		case 4:
			
			String query3 = "select * from demo1";//  name ,
			ResultSet rs = getDBConnectionCRUD().executeQuery(query3); //select query
			while(rs.next())//
			{
				System.out.println(rs.getInt("id")+" "+rs.getString("name")+" "+rs.getString("address"));
			}
			break;
			
			default:
				System.out.println("invalid enter valid number");
				break;
		}
	}
}