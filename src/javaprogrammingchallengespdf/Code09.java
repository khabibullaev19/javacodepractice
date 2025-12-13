package javaprogrammingchallengespdf;

public class Code09 {

    /*

        Write a program to remove the given Character
        from the given String?
            Ex: nacre Software
            Remove character: a
            Output: ncre Softwre

     */

    private static String removeGivenChar(String word, char character) {
        String result = "";

        for (int i = 0; i < word.length(); i++) {
            if (!(word.charAt(i) == character)){
                result += word.charAt(i);
            }else {
                continue;
            }


        }

        return result;

    }

    public static void main(String[] args) {

        System.out.println(removeGivenChar("Software Engineer",'f'));

    }

}
