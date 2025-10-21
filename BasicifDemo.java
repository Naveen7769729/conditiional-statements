package com.codegnan.controlstatements;
import java.util.Scanner;

public class BasicifDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number");
		int number=scanner.nextInt();
		if(number>0) {
			System.out.println("the number"+number+"is positive");
			}
		else {
			System.out.println("this is negative");
		}
		System.out.println("this statement always execute");
	}

}
