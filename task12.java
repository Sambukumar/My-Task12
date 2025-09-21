package mysqlprgm;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class task12 {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		//create connection
		java.sql.Connection con=  DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root","Iamsam@94");
		//create statement/query
		java.sql.Statement stmt = con.createStatement();
		

		String s1= "insert into emp values (101,'Jenny',25,10000)" ;
		String s2="insert into emp values (102,'Jacky',30,20000)"; 
		String s3="insert into emp values (103,'Joe',20,40000)";
		String s4="insert into emp values (104,'John',40,80000)";
		String s5="insert into emp values (105,'Shameer',25,90000)";
		
		//execute statement/query
		stmt.execute(s1);
		stmt.execute(s2);
		stmt.execute(s3);
		stmt.execute(s4);
		stmt.execute(s5);
		
		
		//close connection
		con.close();
	}

}
