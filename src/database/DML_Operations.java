package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DML_Operations {

	public static void main(String[] args) throws SQLException {
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/world", "root", "1234");
		Statement st= con.createStatement();
	//	String q="insert into city values(10001,'India','IND','panvel',100000)";
	//	String q="delete from city where id=1";
		String q="update city set Name='UAE' where id=10001";
		
		st.executeUpdate(q);
		System.out.println("done");

	}

}
