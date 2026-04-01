package com.ibm.day3.Multithreading;

public class MultiThreadingDemo {

	public static void main(String[] args) {

			
		
//			System.out.println("Start");
//			 ThreadsDemo obj1 = new ThreadsDemo();
//				obj1.printNums();
//	       	ThreadsDemo obj2 = new ThreadsDemo();
//				obj2.printNums();
//				ThreadsDemo obj3 = new ThreadsDemo();
//			obj3.printNums();
//		    		System.out.println("End");
//			}
		
      System.out.println("Start");
	  Thread obj1 = new Thread(new ThreadsDemo());
	  obj1.start();
  	   Thread obj2 = new Thread(new ThreadsDemo());
		obj2.start();
		ThreadsDemo obj3 = new ThreadsDemo();
	   obj3.start();
   		System.out.println("End");
	}

		
	}
	


