//Problem Statement
//You are developing a banking system where an account must maintain a minimum balance of ₹1000.
// If a withdrawal causes the balance to go below the minimum limit, the system should throw a custom exception.

package exception;
import java.util.Scanner;
public class MinimumBalanceRule {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		int balance= 5000;
		int min_balance = 500;
		int withdrawl = 0;
		
		System.out.println("Wellcome to SBI Account.");
		System.out.println("1. Check bank balance");
		System.out.println("2. Withdrawl");
		System.out.print("Choose Any Option : ");
		int choice = read.nextInt();
		
		switch(choice) {
		case 1:
			System.out.print("Your corrent balance : " +balance);
		break;
		case 2:
			System.out.print("Enter the amount : ");
			withdrawl = read.nextInt();
			System.out.println("===WITHDRAWL SUCCESSFUL===");

			System.out.print("Available balance : " +(balance-withdrawl));
//			break;

		}
		
		//catch the exception
		try{
			//condition
			if(withdrawl >= (balance - min_balance)) {
				throw new MinBalanceExp("Low balance!");
			}
			
		}
		catch(MinBalanceExp ob){
			ob.printStackTrace();
		}
	}
}

//create your own exception
class MinBalanceExp extends Exception{
	public MinBalanceExp(String msg) {
		super(msg);
	}
	
}