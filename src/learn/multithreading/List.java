package learn.multithreading;

import java.util.ArrayList;

public class List {
    public static void main(String[] args) {
        ArrayList list = new ArrayList(); // Raw type
        list.add("Hello"); // index: 0
        list.add(123);  // index: 1
        System.out.println(list);
//        String str = (String) list.get(1); // ❌ ClassCastException: Integer cannot be cast to String
        String str = (String) list.get(0); // It will run perfectly
        System.out.println(str);


    }
}
