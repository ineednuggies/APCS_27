/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
			System.out.print("What is your full name (first and last) : ");
			String name = sc.nextLine();
			int index = name.indexOf(" ");
			System.out.println(name.substring(index+1));		
	}
}
