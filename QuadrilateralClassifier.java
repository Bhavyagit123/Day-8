package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class QuadrilateralClassifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter four sides:(a,b,c,d)");
		int a=scanner.nextInt();
		int b=scanner.nextInt();
		int c=scanner.nextInt();
		int d=scanner.nextInt();
		String type;
		if(a==b && b==c && c==d) {
			type="Square";
		}else {
			if(a==c && b==d) {
				type="Rectangle";
			}else {
				type="Other";
			}
		}
          System.out.println(type);
          scanner.close();

	}

}
