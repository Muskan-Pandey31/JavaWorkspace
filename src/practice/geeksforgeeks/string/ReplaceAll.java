package practice.geeksforgeeks.string;

import javax.sound.midi.Soundbank;

public class ReplaceAll {
    int convertfive(int num) {
        // Your code here

        String s = String.valueOf(num);
        num = Integer.parseInt(s.replace("0", "5"));
        System.out.println(num);
        return num;

    }
    public static void main(String[] args) {
        ReplaceAll ra = new ReplaceAll();
        ra.convertfive(100020001);

    }
}
