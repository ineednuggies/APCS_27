/*
   * Author:
   * Date:
   * Collaborator(s):
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
      String sentence;
		Scanner sc = new Scanner(System.in);
      String text = sc.nextLine();
      String vowels = "aeiou";
      String consonants = "bcdfghjklmnpqrstvwxyz";
      int wordstart = 0;
      int wordend;

      for(String n: text.split(" ")){
         
         if(n.equals(" ")){
            wordstart = text.indexOf(n);
            String temp = text.substring(n);
            wordend = temp.indexOf(" ");
            String word = text.substring(wordstart,wordend);
            System.out.println(word);
         }
         
      }

	}
}
