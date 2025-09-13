package interviewcodingforfreshers;

public class CountVowelsAndConsonant {
    public static void main(String[] args) {
        String s = "Hello World";
        for (int i = 0; i <= s.length() - 1; i++){
            if (s.equals(s.matches(".*[aeiou].*"))){
                System.out.println(s.charAt(i));
            }
        }
    }
}

