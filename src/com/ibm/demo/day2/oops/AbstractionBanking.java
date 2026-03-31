package com.ibm.demo.day2.oops;

public class AbstractionBanking {

	public static void main(String[] args) {
	// TODO Auto-generated method stub
		 HdfcBank hd= new HdfcBank();
		 hd.doKyc();
		 IcicBank ic=new IcicBank();
		 ic.doKyc();

	}

}
