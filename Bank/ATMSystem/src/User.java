
public class User 
{
	  private String accountNumber;
	    private String name;
	    private int pin;
	    private double balance;

	    public User(String accountNumber, String name, int pin, double balance) {
	        this.accountNumber = accountNumber;
	        this.name = name;
	        this.pin = pin;
	        this.balance = balance;
	    }

	    public String getAccountNumber() {
	        return accountNumber;
	    }

	    public String getName() {
	        return name;
	    }

	    public int getPin() {
	        return pin;
	    }

	    public double getBalance() {
	        return balance;
	    }

}
