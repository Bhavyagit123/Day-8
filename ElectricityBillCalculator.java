package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class ElectricityBillCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter no.of units consumed:");
		int units=scanner.nextInt();
		System.out.println("Are you a senior citizen?(yes/no):");
		String senior=scanner.next();
		double bill=0;
		if(units<=100) {
			bill=units*1.50;
		}else {
			if(units<=200) {
				bill=100 * 1.50 + (units - 100) * 2.00;
			}else {
				if(units<=300) {
					bill=100 * 1.50 + 100 * 2.00 + (units - 200) * 3.00;
				}else {
					bill=100 * 1.50 + 100 * 2.00 + 100 * 3.00 + (units - 300) * 5.00;
				}
			}
			
		}
		
		 bill = (bill > 1000) ? bill + (bill * 0.10) : bill;
		 bill = (senior.equals("yes")) ? bill - (bill * 0.05) : bill;
		 System.out.println("Total Electricity Bill: ₹" + bill);
		 scanner.close();

	}

}
