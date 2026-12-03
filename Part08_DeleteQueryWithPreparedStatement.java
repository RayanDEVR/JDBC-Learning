
import java.sql.*;
import java.util.Scanner;

public class Part08_DeleteQueryWithPreparedStatement {

	public static void main(String[] args) {
		Connection connect = null;
		PreparedStatement pstmnt = null;

		try {
			connect = JdbcUtil.getConnection();

			String sql = "DELETE FROM studentinfo WHERE id=?";
			pstmnt = connect.prepareStatement(sql);

			try (Scanner sc = new Scanner(System.in)) {
				System.out.println("Please, enter info that needs to be deleted");

				System.out.print("Enter the ID: ");
				int id = sc.nextInt();

				pstmnt.setInt(1, id);

				int rowAffected = pstmnt.executeUpdate();

				if (rowAffected == 0)
					System.out.println("Unable to delete the data");
				else
					System.out.println("Data deleted successfully");
			}
		}

		catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		finally {
			try {
				JdbcUtil.closeConnection(connect, pstmnt);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

}
