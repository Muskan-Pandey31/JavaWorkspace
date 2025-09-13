package learn.string.string.stringmethods;

public class IntStreamCharsMethods {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello Java");
        String str = sb.toString();

        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }

    }
}
