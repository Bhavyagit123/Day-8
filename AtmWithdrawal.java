package com.codegnan.controlstatements;

import java.util.Scanner;

public class AtmWithdrawal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double balance=1000;
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the Withdrawal Amount:");
		double amount=scanner.nextDouble();
		if(amount<=balance) {
			balance -= amount;
			System.out.println("Withdrawal Successful, Remaining balance is "+balance);
			}else {
				System.out.println("Insufficient Funds");
			}
		

	}

}
