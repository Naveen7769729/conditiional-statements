package com.codegnan.controlstatements;
import java.util.Scanner;
public class trafficsimulator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		String lightState=scanner.next();
		System.out.println("enter lightstate(Green/yellow/Red");
		System.out.println("enter hour(0-23");
		int hour=scanner.nextInt();
		boolean isDaytime=(hour>=6 && hour <=18);
		String action = null;
		if(lightState.equalsIgnoreCase("green")) {
			action="Go";
		}else {
			if(lightState.equalsIgnoreCase("red")) {
				action="stop";
			}else {
				if(lightState.equalsIgnoreCase("yellow")) {
					if(isDaytime) {
						action="slow";
					}else {
						action="Invalid light state";
					}
				}
			}
		}
		// TODO Auto-generated method stub
		System.out.println(action);
		scanner.close();
	}
}
