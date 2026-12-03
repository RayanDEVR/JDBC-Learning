
import java.sql.*;

public class Part03_UpadateQuery {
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

		String sql = "UPDATE studentinfo SET city = 'Khulna' WHERE id = 3";
		int row = statement.executeUpdate(sql);

		// process the result

		if (row == 0)
			System.out.println("Unable to change the data");

		else
			System.out.println("Data changed successfully");

		// close the resources

		statement.close();
		connect.close();
	}

}
