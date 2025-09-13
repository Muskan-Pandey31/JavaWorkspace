package practice.geeksforgeeks;

public class ReverseAString {
    static String conRevstr(String S1, String S2) {
        // code here
         String s3 = S1 + S2;
      for (int i = s3.length() - 1; i >= 0; i--){
          System.out.print(s3.charAt(i));

      }
      return s3;

    }
    public static void main(String[] args) {

        conRevstr("Geeks", "forGeeks");

    }
}
