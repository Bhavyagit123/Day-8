package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class TaxPercentage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter income:");
		int income=scanner.nextInt();
		double percentage;
		if(income<=10000) {
			percentage=0;
		}else {
			if(income<=50000) {
				percentage=10;
			}else {
				if(income<=100000) {
					percentage=20;
				}else {
					percentage=30;
				}
			}
		}
         System.out.println("Tax Percenatage:"+percentage);
         scanner.close();
         

	}

}
