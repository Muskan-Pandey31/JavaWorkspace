package colectionsframework.collections.list.arraylist;

import java.util.ArrayList;

public class Constructors {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<>();
        System.out.println(num.size());
        for (int i = 0; i <= 16; i++){
            num.add(i);
            System.out.println(num + " " + " Size: "+ num.size());
        }


    }
}
