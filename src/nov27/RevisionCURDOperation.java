package nov27;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class RevisionCURDOperation {

	public static void main(String[] args) throws SQLException {
		
		String url ="jdbc:mysql://localhost:3306/nirmaan";
		String un = "root";
		String pass="Admin@123";
		Connection con = DriverManager.getConnection(url, un, pass);
        Statement st = con.createStatement();
        String query = "Insert into college(id ,name,city,capacity,university_name) values(90,'AniketClg','delhi',50000,'ISCE')";
		int row = st.executeUpdate(query);
         if(row > 0)     //insert
         {
        	 System.out.println("Record inserted 27 Nov");
         }else
        	 System.out.println("Recrod not inserted nov27");
	}
}
