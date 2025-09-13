package practice.string;

import java.util.Scanner;

public class HRReverseProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String A=sc.next();


        for(int i = A.length() - 1; i >= 0; i--){
            System.out.print(A.charAt(i));
        }
    }
}
