import java.util.Scanner;

public class SavingsAccount extends BankingSysttem {
	// SavingsAccount → inherits from Account (interestRate)

	public void interestRate() {
		double irate = 12;
		double year;
		SavingsAccount bal = new SavingsAccount();
		System.out.println("SAVINGS ACCOUNT YERS WISE INTEREST ");
		System.out.println("CHECK THE INTEREST ");
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER YEAR:");
		year = sc.nextDouble();
		double at = (bal.getBalance() * irate * year / 100);
		System.out.println("TOTAL INTEREST ON YOUR BALANCE : "+(at) +"  "+year + " PER YEAR");
	}

}
