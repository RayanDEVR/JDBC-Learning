
import java.sql.*;
import java.util.Scanner;

public class Part07_UpdateQueryWithPreparedStatement {					

	public static void main(String[] args) {
		Connection connect = null;
		PreparedStatement pstmnt = null;
		
		try {
			connect = JdbcUtil.getConnection();
			
			String sql = "UPDATE studentinfo SET age=? WHERE id=?";
			pstmnt = connect.prepareStatement(sql);
			
			try (Scanner sc = new Scanner(System.in)) {
				System.out.println("Please, enter info that needs to be updated");
				
				System.out.print("Enter the ID: ");
				int id = sc.nextInt();
				
				System.out.print("Enter the new age: ");
				int age = sc.nextInt();
				
				pstmnt.setInt(1, age);
				pstmnt.setInt(2, id);
				
				int rowAffected = pstmnt.executeUpdate();
				
				if(rowAffected == 0)
					System.out.println("Unable to update the data");
				else
					System.out.println("Data updated successfully");
			}
		}
		
		catch (SQLException e) {
			e.printStackTrace();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				JdbcUtil.closeConnection(connect, pstmnt);
			}
			catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

}
