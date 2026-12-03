
import java.sql.*;
import java.util.Scanner;

public class Part06_UserInput {
	public static void main(String[] args) {

		Connection connect = null;
		PreparedStatement prdstm = null;

		try {

			connect = JdbcUtil.getConnection();

			// execute query

			String query = "INSERT INTO studentinfo(id, name, age, city) VALUES(?, ?, ?, ?)";
			prdstm = connect.prepareStatement(query);

			System.out.println("Please, enter the following details to be stored in Database.");
			try (Scanner sc = new Scanner(System.in)) {
				System.out.print("Enter the id: ");
				int id = sc.nextInt();

				System.out.print("Enter the name: ");
				String name = sc.next();

				System.out.print("Enter the age: ");
				int age = sc.nextInt();

				System.out.print("Enter the city: ");
				String city = sc.next();

				prdstm.setInt(1, id);
				prdstm.setString(2, name);
				prdstm.setInt(3, age);
				prdstm.setString(4, city);
			}

			int row = prdstm.executeUpdate();

			// process the result
			if (row == 0)
				System.out.println("Failed to add the data");

			else
				System.out.println("Data added successfully");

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
				JdbcUtil.closeConnection(connect, prdstm);
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}

}
