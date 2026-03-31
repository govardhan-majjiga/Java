package lab2.ex02;

import java.util.Scanner;
import java.util.TreeSet;

public class secondSmallestElements {
	static int secondSmallestnumber(int []arr) {
		int first =Integer.MAX_VALUE;
		int second =Integer.MAX_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] <first) {
				second=first;
				first=arr[i];
			}else if(arr[i] <second && arr[i]!= arr.length) {
				second=arr[i];
			}
		}
		return second;
		
	}
	static int secondhighestnum(int []arr) {
		int first =Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>first) {
				second =first;
				first=arr[i];
			}else if(arr[i] >second && arr[i] != arr.length) {
				second=arr[i];
			}
		}
		return second;
		
	}
	

	static int secondHighest(int[] arr) {
	    TreeSet<Integer> set = new TreeSet<>();

	    for (int num : arr) {
	        set.add(num);
	    }

	    if (set.size() < 2) {
	        return -1;
	    }

	    // remove largest
	    set.pollLast();

	    // now last is second highest
	    return set.last();
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int res=secondHighest(arr);
		System.out.println(res);
	}
	

}
