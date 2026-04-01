package com.ibm.demo.day3.wrapper;

import java.util.Scanner;

public class UncheckedExceptionDemo {
    
    static void divide() {
        Scanner sc = new Scanner(System.in);
         

        while (true) {
            try {
                System.out.println("Enter an int:");
               int num1 = sc.nextInt();

                System.out.println("Enter another int:");
               int  num2 = sc.nextInt();

                int result = num1 / num2;
                System.out.println("Result: " + result);
                

            } catch (ArithmeticException e) {
                System.out.println(" Do not divide by 0, you fool!");
                UncheckedExceptionDemo.divide();

            } 
        }

       
    }

    public static void main(String[] args) {
        System.out.println("Start");
        UncheckedExceptionDemo.divide();
        System.out.println("End");
    }
}