package learn.variables.globalvariables;


import java.util.Scanner;

public class GlobalOrInstanceVariables {
    int i;
    int y;
    String s;
    public static void main(String[] args) {
        GlobalOrInstanceVariables gc = new GlobalOrInstanceVariables();
        Scanner sc = new Scanner(System.in);
        gc.i = sc.nextInt();
        gc.y = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        gc.s = sc.nextLine();
        System.out.println(gc.i);
        System.out.println(gc.y);
        System.out.println(gc.s);
        
    }
}
