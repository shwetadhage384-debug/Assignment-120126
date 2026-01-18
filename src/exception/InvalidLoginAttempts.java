package exception;

import java.util.Scanner;

public class InvalidLoginAttempts {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		int correctPassword = 1234;
		boolean isSuccess = false;
		int password =0;
		
		for(int i = 1; i <=3; i++) {
			System.out.print("Enter Login Password : ");
			password = read.nextInt();
			
			if(password == correctPassword) {
				System.out.println("Access Granted!");
				isSuccess= true;
				break;
			}
			else {
				System.out.println("Incorrect Password try again!");
			}
		}
		
		try {
			if(!isSuccess) {
				throw new LoginAttemptExceededException("ACCOUNT IS LOCKED");
			}
		}
		catch(LoginAttemptExceededException ob){
				ob.printStackTrace();
		}
		
	}

}

class LoginAttemptExceededException extends RuntimeException {
	public LoginAttemptExceededException(String msg) {
		super(msg);
	}
}
