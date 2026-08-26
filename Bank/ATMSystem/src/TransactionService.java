import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionService 
{
	 public void saveTransaction(String accNo, String type, double amount) {

	        try {

	            Connection con = DBConnection.getConnection();

	            String query = "INSERT INTO transactions(account_number, type, amount) VALUES (?, ?, ?)";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, accNo);
	            ps.setString(2, type);
	            ps.setDouble(3, amount);

	            ps.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	

}
