
import java.util.Scanner;

public class BankingSysttem {
	/*
	 * INTERVIEW QUESTIONS Banking System Account → base class (accountNumber,
	 * balance)
	 * 
	 * SavingsAccount → inherits from Account (interestRate)
	 * 
	 * PremiumSavingsAccount → inherits from SavingsAccount (additional benefits,
	 * higher limits)
	 */

	private static long accountNumber;
	private static double balance;
	private static String name;

	public void newacco() {
		BankingSysttem pr = new BankingSysttem();

		System.out.println("\n----Cretae a new account ----");
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER ACCOUNT HOLDER  NAME: ");
		String cc = sc.nextLine();
		pr.setName(cc);
		System.out.print("ENTER ACCOUNT NUMBER :");
	    final long a= sc.nextLong();
		pr.setAccountNumber(a);
		System.out.print("ADD BALANCE ");
		double b = sc.nextDouble();
		pr.setBalance(b);
		System.out.println();
	}

	public void account() {
		BankingSysttem pr = new BankingSysttem();
		System.out.println();
		System.out.println("Account section");
		boolean ab = true;
		Scanner sc = new Scanner(System.in);
		while (ab) {
			System.out.println("-------------------------------");
			System.out.println("1-> ACCOUNT details");
			System.out.println("2->CHECK BALANCE ");
			System.out.println("3->DEPOSITE");
			System.out.println("4->WITHDRAW ");
			System.out.println("5-> EXIT");
			System.out.print("ENTER CHOICE :");
			int choice = sc.nextInt();
			System.out.println();
			switch (choice) {
			case 1:
				System.out.println("Account Details:-");
				System.out.println("ACCOUNT HOLDER NAME :"+pr.getName());
				System.out.println("YOUR ACCO NO : " + pr.getAccountNumber());
				break;
			case 2:
				System.out.println("YOUR CURRTENT BALANCE : " + pr.getBalance());
				break;
			case 3:
				System.out.print("ADD DEPOSITE AMMOUNT :");
				double depo = sc.nextDouble();
				balance += depo;
				break;
			case 4:
				System.out.print("ENTER WITHDRAW AMMOUNT: ");
				double with = sc.nextDouble();
				if (balance > with) {
					if (with % 100 == 0) {
						balance = balance - with;
					} else {
						System.out.println("ENTER CORRECT NUMBER ");

					}
				} else {
					System.out.println("INVALID BALANCE ");
					System.out.println("ENTER CORRECT NUMBER");
				}
				break;

			default:
				System.out.println("thank you..................");
				ab = false;
				break;

			}
		}
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public static double getBalance() {
		return balance;
	}

	public static void setBalance(double balance) {
		BankingSysttem.balance = balance;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	

}
