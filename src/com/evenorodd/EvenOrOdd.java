package com.evenorodd;

import java.util.Scanner;

public class EvenOrOdd {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter value");
		int n=sc.nextInt();
		if(n%2==0) {
			System.out.println(n+"this is a even number");
		}
		else {
			System.out.println(n+  "this is a odd number");
		}
	}

}
