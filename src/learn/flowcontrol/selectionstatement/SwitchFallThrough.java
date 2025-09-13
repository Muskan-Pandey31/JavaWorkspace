package learn.flowcontrol.selectionstatement;

import java.util.Scanner;

public class SwitchFallThrough {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int x = sc.nextInt();
        switch (a){
            case 1:
            case 2:
            case 3:
                System.out.println("Hello");

            case 4:
            case 5:
            case 6:
                System.out.println("Hey bro");
        }
    }
}
