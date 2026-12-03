
import java.sql.*;

public class Part04_SelectQuery {

	public static void main(String[] args) throws SQLException {

		Connection connect = null;
		Statement statement = null;

		try {

			connect = JdbcUtil.getConnection();

			// Creating Statement

			statement = connect.createStatement();

			// execute query

			String sql = "SELECT * FROM studentinfo";
			ResultSet rs = statement.executeQuery(sql);

			// process the result

			while (rs.next()) {
				// int id = rs.getInt(1); //way 1
				// String name = rs.getString(2);
				// int age = rs.getInt(3);
				// String city = rs.getString(4);
				//
				// System.out.println(id + " " + name + " " + age + " " + city);

				// System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3)
				// + " " + rs.getString(4)); //way 2

				System.out.println(rs.getInt("id") + "	" + rs.getString("name") + " 	" + rs.getInt("age") + " 	"
						+ rs.getString("city")); // way 3-declaring column name
			}

		}

		// close the resources

		finally {
			try {
				JdbcUtil.closeConnection(connect, statement);
			}

			catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

}
