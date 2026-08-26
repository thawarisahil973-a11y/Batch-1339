import java.sql.*;

public class ATMService 
{
	  TransactionService ts = new TransactionService();

	    // Register User
	    public void register(User user) {

	        try {

	            Connection con = DBConnection.getConnection();

	            String query = "INSERT INTO users VALUES (?, ?, ?, ?)";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, user.getAccountNumber());
	            ps.setString(2, user.getName());
	            ps.setInt(3, user.getPin());
	            ps.setDouble(4, user.getBalance());

	            ps.executeUpdate();

	            System.out.println("✅ Account Created Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Login
	    public boolean login(String accNo, int pin) {

	        try {

	            Connection con = DBConnection.getConnection();

	            String query = "SELECT * FROM users WHERE account_number=? AND pin=?";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, accNo);
	            ps.setInt(2, pin);

	            ResultSet rs = ps.executeQuery();

	            return rs.next();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return false;
	    }

	    // Check Balance
	    public void checkBalance(String accNo) {

	        try {

	            Connection con = DBConnection.getConnection();

	            String query = "SELECT balance FROM users WHERE account_number=?";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, accNo);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {

	                System.out.println("💰 Current Balance: " + rs.getDouble("balance"));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Deposit
	    public void deposit(String accNo, double amount) {

	        try {

	            Connection con = DBConnection.getConnection();

	            String query = "UPDATE users SET balance = balance + ? WHERE account_number=?";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setDouble(1, amount);
	            ps.setString(2, accNo);

	            ps.executeUpdate();

	            ts.saveTransaction(accNo, "DEPOSIT", amount);

	            System.out.println("✅ Deposit Successful");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Withdraw
	    public void withdraw(String accNo, double amount) {

	        try {

	            Connection con = DBConnection.getConnection();

	            String balanceQuery = "SELECT balance FROM users WHERE account_number=?";

	            PreparedStatement checkPs = con.prepareStatement(balanceQuery);

	            checkPs.setString(1, accNo);

	            ResultSet rs = checkPs.executeQuery();

	            if (rs.next()) {

	                double balance = rs.getDouble("balance");

	                if (balance >= amount) {

	                    String query = "UPDATE users SET balance = balance - ? WHERE account_number=?";

	                    PreparedStatement ps = con.prepareStatement(query);

	                    ps.setDouble(1, amount);
	                    ps.setString(2, accNo);

	                    ps.executeUpdate();

	                    ts.saveTransaction(accNo, "WITHDRAW", amount);

	                    System.out.println("✅ Withdrawal Successful");

	                } else {

	                    System.out.println("❌ Insufficient Balance");
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Mini Statement
	    public void miniStatement(String accNo) {

	        try {

	            Connection con = DBConnection.getConnection();

	            String query = "SELECT * FROM transactions WHERE account_number=?";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, accNo);

	            ResultSet rs = ps.executeQuery();

	            System.out.println("\n------ TRANSACTION HISTORY ------");

	            while (rs.next()) {

	                System.out.println(
	                        rs.getInt("transaction_id")
	                                + " | "
	                                + rs.getString("type")
	                                + " | "
	                                + rs.getDouble("amount")
	                                + " | "
	                                + rs.getTimestamp("transaction_date")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
