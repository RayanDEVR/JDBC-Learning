
import java.sql.*;

public class JdbcUtil {
	
	static {
		//Load and Register the Driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} 
		
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	
	}

	
	public static Connection getConnection() throws SQLException {
		//Establish the connection
		
				String url = "jdbc:mysql://localhost:3306/jdbclearning";
				String user = "root";
				String password = "My._SQL";
				return DriverManager.getConnection(url, user, password);	
	}
	
	
	public static void closeConnection(Connection connect, Statement statement) throws SQLException {
		statement.close();
		connect.close();
	}
}
