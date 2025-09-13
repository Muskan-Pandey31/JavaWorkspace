package practice.arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class StringArray {
    public static void main(String[] args) {
//      Array
        int i = 4;
        String[ ] arr = new String[i];
        arr[0] = "Animal";
        arr[1] = "B";
        arr[2] = "C";
        System.out.println(Arrays.toString(arr));

//      ArrayList
        ArrayList al = new ArrayList();
        al.add("Animal");
        al.add(5);
        al.add('a');
        System.out.println(al);

//      Generic
        ArrayList<String> al1= new ArrayList<>();
        al1.add("muskan");
        al1.add("a");
        System.out.println(al1);

    }
}
