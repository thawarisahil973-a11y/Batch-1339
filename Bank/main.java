import java.util.Scanner;

public class main {
	public static void main(String[] args) {
		PremiumSavingsAccount pr = new PremiumSavingsAccount();
		System.out.println("******* -WEL COME TO BANK- ******** ");

		 pr.newacco();
		while (true) {
			System.out.println("-----BANK MENU-----");
			System.out.println("---------------------");
			System.out.println("1->ACCOUNT STATUS ");
			System.out.println("2->INTEREST ENQURY");
			System.out.println("3->BENIFITS ");
			System.out.print("ENETR CHOICE  : ");
			Scanner sc = new Scanner(System.in);
			int a = sc.nextInt();
			switch (a) {
			case 1:
				pr.account();
				break;
			case 2:
				pr.interestRate();
				break;
			case 3:
				pr.premiumBenefits();
				break;
			default:
				System.out.println("inavlid choice");
				break;

			}
			System.out.println();
		}

	}
}
