package com.codegnan.controlstatements;

public class TicketPricing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String passengertype="Adult";//child,adult,senior
		String bookingTime="Early";//early,normal,last-minute
		boolean isMember=true;
		double basePrice=5000;
		//passenger time Discount
		if(passengertype.equalsIgnoreCase("child")) {
			basePrice*=0.5;
		}else {
			if(passengertype.equalsIgnoreCase("senior")) {
				baseprice*=0.8;
			}else {
				if(passengertype.equalsIgnoreCase("adult")) {
					//no discount
				}else {
					System.out.println("Invalid passneger type");
					return;
				}
			}
		}
		//booking time

	}

}
