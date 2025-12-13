package javaprogrammingchallengespdf;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Code08 {

    /*
        Write a program to print Highest occurred
        character from given String?
            Ex: aaaaabbcddddd
            Output: a
     */

    public static void main(String[] args) {
        System.out.println(countMaxOccurrenceOfChar("aaaaabbcddddd"));
    }

    private static String countMaxOccurrenceOfChar(String str) {
        String result = "";
        int c = 0;
        int max = 0;

        for(int i=0;i<str.length();i++) {

            int count = 1;

            if(str.charAt(i)!=' ') {
                for(int j=i+1;j<str.length();j++) {if(str.charAt(i)==str.charAt(j) && i!=j) {
                    count++;
                }
                }
                if(max<count) {
                    max=count;
                    result+=str.charAt(i);
                }
            }
        }
        return result;
    }

}
