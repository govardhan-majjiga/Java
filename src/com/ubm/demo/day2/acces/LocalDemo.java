package com.ubm.demo.day2.acces;

import javax.swing.text.html.HTMLEditorKit.InsertHTMLTextAction;

public class LocalDemo {

	static int staticField = 10;
 	  int instanceField = 20;
 	  
 	  void intac() {
 		  System.out.println(instanceField);
 	  }

	public static void main(String[] args) {
		LocalDemo.staticMethod();
		LocalDemo obj = new LocalDemo();
		obj.instanceMethod();
	
		System.out.println(staticField);
                 System.out.println(obj.instanceField);
	}

	static void staticMethod() {
		System.out.println("this is from a static method");
		System.out.println(staticField);
		LocalDemo obj =new LocalDemo();
		System.out.println(obj.instanceField);
	}

	void instanceMethod() {
		System.out.println("this is from an instance method");
		System.out.println(staticField);
		System.out.println(instanceField);
	}

}
