package lab01.ex01;

import java.util.Scanner;

public class sumOfcudes {
     public static int sumOfcubes(int n) {
    	 int sum =0;
    	 while (n>0){
    		 int digit =n%10;
    		 sum +=digit*digit*digit;
    		 n=n/10;
    		 
    	 }
    	 return sum;
     }
     public static void main(String []args) {
    	 Scanner sc=new Scanner(System.in);
    	 int n=sc.nextInt();
    	 int res=sumOfcubes(n);
    	 System.out.println(res);
     }
}
