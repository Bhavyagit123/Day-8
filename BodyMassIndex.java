package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class BodyMassIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter weight in kilograms:");
		double weight=scanner.nextDouble();
		System.out.println("Enter height in meters:");
		double height=scanner.nextDouble();
		double bmi=weight / (height * height);
		String category;
		if(bmi<18.5) {
			category="Underweight";
		}else {
			if(bmi<2.50) {
				category="Normal";
			}else {
				if(bmi<30.0)
				 {
					category="overweight";
				}else {
					category="Obese";
				}
			}
			
		}
		System.out.printf("BMI: %.2f\n", bmi);
		System.out.println("Category: " + category);

	}

}
