package exception;

import java.util.Scanner;

public class AgeEligibilityCheck {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		System.out.println("Register -> ");
		System.out.print("Enter your name : ");
		String name = read.next();
		
		System.out.print("Enter your age : ");
		int age = read.nextInt();
		
		try {
			//condition -> if age is not in rage of 21 and 35 program shows exception
			if(age <= 21 && age >= 35) {
				throw new InvalidAgeException("Invalid age!");
			}
			System.out.println("Eligible");
			
		}
		catch(InvalidAgeException ob){
			ob.printStackTrace();
		}
		
	}
}

class InvalidAgeException extends RuntimeException{
	public InvalidAgeException(String msg){
		super(msg);
	}
}