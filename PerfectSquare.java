package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class PerfectSquare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter a number:");
		int num=scanner.nextInt();
		if(num>=0) {
			 int sqrt = (int) Math.sqrt(num); 
			 if (sqrt * sqrt == num) {
	                System.out.println("Perfect Square");
	            } else {
	                System.out.println("Not Perfect Square");
	            }
	        } else {
	            // Negative numbers can't be perfect squares
	            System.out.println("Not Perfect Square");
	            scanner.close();
	        }

	}

}
