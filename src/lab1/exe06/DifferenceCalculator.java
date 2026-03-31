package lab1.exe06;

import java.util.Scanner;

public class DifferenceCalculator {

	    
	    public int calculateDifference(int n) {
	        int sum = 0;
	        int sumOfSquares = 0;

	        for (int i = 1; i <= n; i++) {
	            sum += i; 
	            // sum of squares
	            sumOfSquares += i * i;    
	        }

	        int squareOfSum = sum * sum;

	        return sumOfSquares - squareOfSum;
	    }

	  
	    public static void main(String[] args) {
	        DifferenceCalculator obj = new DifferenceCalculator();

	        Scanner sc=new Scanner(System.in);
	        int n=sc.nextInt();
	        int result = obj.calculateDifference(n);

	        System.out.println("Difference = " + result);
	    }
	}


