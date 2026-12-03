
import java.sql.*;

public class Part10_LaunchBatch {

	public static void main(String[] args) {
		Connection connect = null;
		PreparedStatement pstmnt = null;

		try {
			connect = JdbcUtil.getConnection();

			String sql = "UPDATE studentinfo SET age=? WHERE id=?";
			pstmnt = connect.prepareStatement(sql);

			pstmnt.setInt(1, 20);
			pstmnt.setInt(2, 1);
			pstmnt.addBatch();

			pstmnt.setInt(1, 18);
			pstmnt.setInt(2, 2);
			pstmnt.addBatch();

			pstmnt.setInt(1, 19);
			pstmnt.setInt(2, 3);
			pstmnt.addBatch();

			pstmnt.setInt(1, 21);
			pstmnt.setInt(2, 5);
			pstmnt.addBatch();

			pstmnt.executeBatch();
			System.out.println("Check DB table");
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
