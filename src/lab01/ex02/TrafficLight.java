package lab01.ex02;

import java.util.Scanner;

public class TrafficLight {
	public static void main(String []args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Traffic Light Simulation");
	        System.out.println("1. Red");
	        System.out.println("2. Yellow");
	        System.out.println("3. Green");
	        System.out.print("Enter your choice (1-3): ");
	        int choice =sc.nextInt();
	        
	        if (choice == 1)
	            System.out.println("STOP");
	        else if (choice == 2)
	            System.out.println("READY");
	        else if (choice == 3)
	            System.out.println("GO");
	        else
	            System.out.println("Invalid choice!");
	}

}
