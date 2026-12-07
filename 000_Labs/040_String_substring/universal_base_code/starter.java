/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {

			Scanner sc = new Scanner(System.in);

			System.out.print("Enter any word you want :");
			String text = sc.nextLine();
			for(int i = 0; i < text.length(); i++){
				System.out.println( i+" "+(text.substring(i,i+1)));
			}


		
	}
}
