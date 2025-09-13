package learn.importlibrary;

import java.util.ArrayList;
import java.util.Scanner;

public class ImportLibrary {
    public static void main(String[] args) {
//        We can resolve this problem by using fully qualified name "java.util.ArrayList l = new java.util.ArrayList();
//        java.util.ArrayList l = new java.util.ArrayList();
        ArrayList l = new ArrayList();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        l.add(6);

        System.out.println(l);
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println(x);

    }
}
