package demo;

import learn.multithreading.byextendingthreadclass.OverloadingRunMethod;

import java.util.Arrays;


public class OverloadObjectArgumentMethod {
    public void showInfo(Object obj){
        System.out.println(obj);
    }

    public void showInfo(String s){

        System.out.println(s);
    }

    public static void main(String[] args) {
        OverloadObjectArgumentMethod o = new OverloadObjectArgumentMethod();
       int[] arr = {1, 2, 3};
       o.showInfo(Arrays.toString(arr));
       Object obj = new Object();
        o.showInfo(obj);
        o.showInfo("Bonjour");
    }
}
