package com.ibm.demo.day3.collactions;

import java.util.ArrayList;
import java.util.List;


public class CollactionsDemo {

	public static void main(String[] args) {
		
     List<String >myfrnd= new ArrayList<>();
     System.out.println("size "+myfrnd.size());
     System.out.println(myfrnd);
     myfrnd.add("sonu");
     myfrnd.add("Monu");
     System.out.println("size" +myfrnd.size());
     System.out.println(myfrnd);
     myfrnd.remove(0);
     System.out.println("size "+myfrnd.size());
     myfrnd.add(" Tonu");
     System.out.println("size "+myfrnd.size());
     
     System.out.println(myfrnd);
     
	}

}
