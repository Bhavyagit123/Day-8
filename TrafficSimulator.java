package com.codegnan.controlstatements;

import java.util.Scanner;

public class TrafficSimulator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Light State(Green/Red/yellow)");
		String lightstate=scanner.next();
		System.out.println("Enter Hour(0-23)");
		int hour=scanner.nextInt();
		boolean isDaytime=(hour>=6 && hour<=18);
		String action;
		if(lightstate.equalsIgnoreCase("green")) {
			action="Go";
		}else {
			if(lightstate.equalsIgnoreCase("red")) {
				action="stop";
			}else {
				if(lightstate.equalsIgnoreCase("yellow")) {
					if(isDaytime) {
						action="slow";
					}else {
						action="stop";
					}
				}else {
					action="Inavlid light state";
				}
			}
		}
		System.out.println(action);
		scanner.close();

	}

}
