
import java.sql.*;
import java.util.Scanner;

public class Part09_SelectQueryWithPreparedStatement {

	public static void main(String[] args) {
		Connection connect = null;
		PreparedStatement pstmnt = null;
		ResultSet rs = null;

		try {
			connect = JdbcUtil.getConnection();

			String sql = "SELECT * FROM studentinfo WHERE id=?";
			pstmnt = connect.prepareStatement(sql);

			try (Scanner sc = new Scanner(System.in)) {
				System.out.println("Please, enter info that needs to be deleted");

				System.out.print("Enter the ID: ");
				int id = sc.nextInt();

				pstmnt.setInt(1, id);

				rs = pstmnt.executeQuery();

				if (rs.next())
					System.out.println(
							rs.getInt(1) + "	" + rs.getString(2) + "	" + rs.getInt(3) + "	" + rs.getString(4));
				else
					System.out.println("There is no record with id " + id);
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
