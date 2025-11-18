package bankingSystem;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		BankApp user1 = new BankApp("IhsaanM", "1234", 1000.0);
		
		System.out.println("enter username: ");
		String u = scanner.nextLine();
		
		System.out.println("enter password: ");
		String p = scanner.nextLine();
		
		boolean loggedIn = user1.checkUsernamePassword(u, p);

		
		while(loggedIn) {
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Exit");
			
			System.out.println("enter your option: ");
			int option = scanner.nextInt();
			
			if (option == 1) {
				System.out.println("Your current balance is: " + user1.getBalance());
			} else if (option == 2) {
				System.out.println("enter deposit amount: ");
				double amount = scanner.nextDouble();
				user1.deposit(amount);
			} else if (option == 3) {
				System.out.println("enter withdraw amount: ");
				double amount = scanner.nextDouble();
				user1.withdraw(amount);
			} else if (option == 4) {
				System.out.println("Exiting Application...");
				break;
			} else {
				System.out.println("Please enter a valid number");
			}
			
		}
	}

}
