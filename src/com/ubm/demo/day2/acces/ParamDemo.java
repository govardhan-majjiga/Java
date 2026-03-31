package com.ubm.demo.day2.acces;

public class ParamDemo{
	

	public static void main(String[] args) {
		System.out.println("....main Method");
//		method.withArgs(10, 20); wiht args
//		method.withParaents(); CE error with on arg
//		method.withParaents(10,20,20); more args aslo not working 
		  method.withArgsNoReturn(10, 20);
		  method.noArgsNoReturn();
		  System.out.println(method.withReturnWithArgs(20, 200));
		  System.out.println( method.withReturnNoArgs());
       	}

}
class method{
//	static void m1() {
//		System.out.println(".....M1.....");
//		
//	}static void noArgsNoReturn() {


	static void withArgsNoReturn(int i, int j) {
		System.out.println(i + j);
//		return i + j; // CE 
	}

	static void noArgsNoReturn() {
		System.out.println(0);
	}

	static int withReturnWithArgs(int i, int j) {
		return i + j;
	}

	static int withReturnNoArgs() {
		return 100;
	}

}