package practice.geeksforgeeks;


public class CheckingVowels {

    String isVowel(char c) {
        // code here

        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
            return "YES";

        }else{
            return "NO";

        }
    }

    public static void main(String[] args) {
        CheckingVowels cv = new CheckingVowels();
        cv.isVowel('a');

    }
}
