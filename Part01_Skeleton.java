
import java.sql.*;

public class Part01_Skeleton {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		// Load and Register the Driver

		Class.forName("com.mysql.cj.jdbc.Driver");

		// Establish the connection
		String url = "jdbc:mysql://localhost:3306/jdbclearning";
		String user = "root";
		String password = "My._SQL";
		Connection connect = DriverManager.getConnection(url, user, password);

		// Creating Statement

		Statement statement = connect.createStatement();

		// execute query
		// process the result

		// close the resources

		statement.close();
		connect.close();
	}

}
