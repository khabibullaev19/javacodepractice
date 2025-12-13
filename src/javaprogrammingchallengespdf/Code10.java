package javaprogrammingchallengespdf;

public class Code10 {

    /*
        Write a program to whether check given string
        contains digits or not?

            Ex: nacre123
                nacre#$

            Output: Given String Contains Digits
                    String not contain Digits Given
     */

    public static String checkDigit(String str) {

        for(int i=0;i<str.length();i++) {

            if(str.charAt(i)>='0' && str.charAt(i)<='9') {
                return "Given String Contains Digits";
            }

        }

        return "Given String not Contains Digits";

    }

    public static void main(String[] args) {

        System.out.println(checkDigit("ferkfr3frj"));

    }

}
