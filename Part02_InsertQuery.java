
import java.sql.*;

public class Part02_InsertQuery {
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

		String sql = "INSERT INTO studentinfo(id, name, age, city) VALUES(1, 'Rayan', 17, 'Dhaka'), (2, 'Samiul', 18, 'Dhaka'), (3, 'Azam', 14, 'Dhaka'), (4, 'Abdullah', 13, 'Dhaka')";
		int row = statement.executeUpdate(sql);

		// process the result

		if (row == 0)
			System.out.println("Unable to insert the data");

		else
			System.out.println("Data inserted successfully");

		// close the resources

		statement.close();
		connect.close();
	}

}
