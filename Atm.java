package com.codegnan.controlstatements;
import java.util.Scanner;
public class Atm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the amount");;
		int amount=scanner.nextInt();
		if(amount<=1000) {
			int remain=1000-amount;
			System.out.println("remaining amount is "+remain);
		}
		else {
			System.out.println("insufficient");
		}

	}

}
