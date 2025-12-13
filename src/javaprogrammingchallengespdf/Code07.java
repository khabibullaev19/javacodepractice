package javaprogrammingchallengespdf;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Code07 {

    /*

        write a program to print all duplicate character
        and their count form the given String?
            Ex: Programming
            Output:
            g: 2
            r: 2
            m: 2

     */

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your word: ");
        String userInput = scan.nextLine();

        System.out.println(printDuplicateCharsAndNum(userInput));

    }

    private static Map<Character,Integer> printDuplicateCharsAndNum(String str) {

        Map<Character,Integer> result = new LinkedHashMap<>();
        char character;

        for (int i = 0; i < str.length(); i++){
            int count = 0;

            if (str.charAt(i) != ' '){

                for (int j = 0; j < str.length(); j++){

                    if (str.charAt(i) == str.charAt(j)){
                        count++;
                    }

                }

                if (count > 1) {
                    character = str.charAt(i);
                    result.put(character, count);
                }

            }

        }

        return result;

    }

}
