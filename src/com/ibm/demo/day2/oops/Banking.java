package com.ibm.demo.day2.oops;


abstract class Rbi{
	abstract void doKyc();
		
}
class HdfcBank extends Rbi{

	@Override
	void doKyc() {
		System.out.println("KYC WITH Aadhar");
	}
	
}
class IcicBank extends Rbi{
	@Override
	void doKyc() {
		 System.out.println("KYC with Pan");
		
	}
}
