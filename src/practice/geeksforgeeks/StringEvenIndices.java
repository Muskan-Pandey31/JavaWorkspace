package practice.geeksforgeeks;

public class StringEvenIndices {
    public static void utility(String s) {
        // code here
        for(int i = 0; i <= s.length() - 1; i++){
            if(i % 2 == 0){
                System.out.print(s.charAt(i));
            }

        }
    }
    public static void main(String[] args) {
        utility("Geeks");

    }
}
