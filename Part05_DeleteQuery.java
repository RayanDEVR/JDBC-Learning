
import java.sql.*;

public class Part05_DeleteQuery {
	public static void main(String[] args) {

		Statement statement = null;
		Connection connect = null;

		try {

			connect = JdbcUtil.getConnection();

			// Creating Statement

			statement = connect.createStatement();

			// execute query

			String sql1 = "DELETE FROM studentinfo WHERE id = 4";
			int row = statement.executeUpdate(sql1);

			// process the result

			if (row == 0)
				System.out.println("Failed to delete the data");

			else
				System.out.println("Data deleted successfully");

		}

		catch (SQLException e) {
			e.printStackTrace();
		}

		catch (Exception e) {
			e.printStackTrace();
		}

		finally {

			// close the resources

			try {
				JdbcUtil.closeConnection(connect, statement);
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}

}
