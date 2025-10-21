package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class ParkingFeeCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Vehicle (car/bike/truck):");
        String vehicleType = scanner.next();
        System.out.println("Enter the arrival time (0-23):");
        int arrivalTime = scanner.nextInt();
        System.out.println("Enter the departure time (0-23):");
        int departureTime = scanner.nextInt();
        if (arrivalTime < 0 || arrivalTime > 23 || departureTime < 0 || departureTime > 23) {
            System.out.println("Invalid hour! Please enter values between 0 and 23.");
            scanner.close();
            return;
        }
        int totalHours;
        if (departureTime >= arrivalTime) {
            totalHours = departureTime - arrivalTime;
        } else {
            totalHours = (24 - arrivalTime) + departureTime; 
        }
        double hourRate = 0;
        if (vehicleType.equalsIgnoreCase("car")) {
            hourRate = 50;
        } else {
            if (vehicleType.equalsIgnoreCase("bike")) {
                hourRate = 30;
            } else {
                if (vehicleType.equalsIgnoreCase("truck")) {
                    hourRate = 100;
                } else {
                    System.out.println("Invalid vehicle type!");
                    scanner.close();
                    return; 
                }
            }
        }

        double totalFee = totalHours * hourRate;
        if (totalHours > 5) {
            double discount = totalFee * 0.20;
            totalFee -= discount;
            System.out.println("20% discount applied: ₹" + discount);
        }

        if (arrivalTime >= 18 || departureTime <= 8) {
            double surcharge = totalFee * 0.50;
            totalFee += surcharge;
            System.out.println("50% surcharge applied: ₹" + surcharge);
        }

        System.out.println("\n---------------------------");
        System.out.println("Total parked hours: " + totalHours);
        System.out.println("Rate per hour: ₹" + hourRate);
        System.out.println("Total parking fee: ₹" + totalFee);
        System.out.println("---------------------------");

        scanner.close();

	}

}
