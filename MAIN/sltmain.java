package SLT.MAIN;

import java.util.Scanner;

public class sltmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a choice");
		int choice=sc.nextInt();
		switch(choice) {
		case 1:System.out.println("enter the csv filename:");
		       break;
		case 2:System.out.println("conduct the game:");
		       break;
		case 3:System.out.println("enter the result");
		       break;
		case 4:System.out.println("display the order of results");
		       break;       
		}
		

	}

}
