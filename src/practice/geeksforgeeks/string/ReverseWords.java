package practice.geeksforgeeks.string;

public class ReverseWords {
    public String reverseWords(String s) {
        // Code here


        s = " i like this program very much ";
        String[] s2 = s.split("\\s");
        for(String str : s2){
            System.out.print(str);

        }

//        for (int i = s2.length - 1; i >= 0; i--){
//            System.out.print(s2[i]);
//        }
        return "";
    }
    public static void main(String[] args) {
        ReverseWords rw = new ReverseWords();
        rw.reverseWords(" i like this program very much ");

    }
}
