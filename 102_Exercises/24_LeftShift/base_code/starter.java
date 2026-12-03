/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");

		/*
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		*/
	}

	public static void printArray(String[] arr){
		for(int n = 0; n < arr.length; n++){
			if (n == arr.length-1){
				System.out.println(arr[n]);
			} else {
			System.out.print(arr[n] +", ");
			}
		}
	}
	public static void leftShift(String [] arr){
		String temp = arr[0];
		 for(int n = 0; n<arr.length-1; n++){
			arr[n] = arr[n+1];
		 }
		 arr[arr.length-1] = temp;
	}

	public static void leftShift(String [] arr, int num){
		for(int i = 0; i < num; i++){
			leftShift(arr);
		}
	}
}
