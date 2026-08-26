import java.util.Scanner;

public class ATMApp
{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATMService service = new ATMService();

        while (true) {
            System.out.println("_____-WELCOME TO SAHIL BANK-_____");	
            System.out.println("\n===== ATM SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Set PIN: ");
                    int pin = sc.nextInt();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    User user = new User(accNo, name, pin, balance);

                    service.register(user);

                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    String loginAcc = sc.next();

                    System.out.print("Enter PIN: ");
                    int loginPin = sc.nextInt();

                    boolean status = service.login(loginAcc, loginPin);

                    if (status) {

                        System.out.println("✅ Login Successful");

                        while (true) {

                            System.out.println("\n1. Check Balance");
                            System.out.println("2. Deposit");
                            System.out.println("3. Withdraw");
                            System.out.println("4. Mini Statement");
                            System.out.println("5. Logout");

                            int option = sc.nextInt();

                            switch (option) {

                                case 1:
                                    service.checkBalance(loginAcc);
                                    break;

                                case 2:

                                    System.out.print("Enter Amount: ");
                                    double dep = sc.nextDouble();

                                    service.deposit(loginAcc, dep);

                                    break;

                                case 3:

                                    System.out.print("Enter Amount: ");
                                    double with = sc.nextDouble();

                                    service.withdraw(loginAcc, with);

                                    break;

                                case 4:

                                    service.miniStatement(loginAcc);

                                    break;

                                case 5:

                                    System.out.println("🔒 Logged Out");
                                    break;
                            }

                            if (option == 5) {
                                break;
                            }
                        }

                    } else {

                        System.out.println("❌ Invalid PIN");
                    }

                    break;

                case 3:

                    System.out.println("Thank You");

                    System.exit(0);
            }
        }
    }

}
