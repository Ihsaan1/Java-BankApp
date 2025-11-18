package bankingSystem;

public class BankApp {
	private String username;
	private final String password;
	private double balance;
	
	public BankApp(String username, String password, double balance) {
		this.username = username;
		this.password = password;
		this.balance = balance;
	}
		
	public boolean checkUsernamePassword(String usernameInput, String passwordInput) {
		if (usernameInput.equals(username) && passwordInput.equals(password)) {
			System.out.println("Login Successful");
			return true;
		} else {
			System.out.println("Incorrect username or password.");
			return false;
		}
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println(amount + " Has been deposited into your account!");
		} else {
			System.out.println("Deposit amount needs to be above $0");
		}
	}
	
	public void withdraw(double amount) {
		if (amount <= balance && amount > 0) {
			balance -= amount;
			System.out.println(amount + " Has been withdrawn from your account!");
		} else if (amount <= 0){
			System.out.println("Withdraw amount needs to be above $0");
		} else {
			System.out.println("Insufficient Funds!");
		}
	}
}
