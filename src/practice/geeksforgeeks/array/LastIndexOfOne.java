package practice.geeksforgeeks.array;

public class LastIndexOfOne {

    public int lastIndex(String s) {
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '1') {
                System.out.println(i);
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        LastIndexOfOne lio = new LastIndexOfOne();
        lio.lastIndex("00001");
    }
}
