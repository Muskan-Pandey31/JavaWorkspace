package practice.string;

import java.util.Arrays;
import java.util.Scanner;

public class UsingSplitMethod {
    public static void main(String[] args) {
        String s = "Hello, how are you???";
        String s2 = s.replaceAll("\\s+", " ");

        String[] s1 = s.split(" ");
        for(String str : s1){
            System.out.print(str);
        }
        System.out.println();
        System.out.println(s2);

    }
}
