package lab01.ex03;

import java.util.Scanner;

public class App {
	public static  int fib1(int n) {
		int a=1, b=1;
		if(n<=1) {
			return 1;
		}
		for(int i=2;i<=n;i++) {
			int c=a+b;
			a=b;
			b=c;
		}
		return b;
		
	}
	static int revfib(int n) {
		if(n<=1) {
			return 1;
		}
		return revfib(n-1)+revfib(n-2);

	}
	public static void main(String []args) {
		Scanner sc=new Scanner (System.in);
		int n=sc.nextInt();
		int res=revfib(n);
		//int res1=fib1(n);
		System.out.println(res);
	}

}
