package learn.variables.staticvariables;

import java.util.Scanner;

public class StaticVariables {
    static int i;
    static int y;
    static String s;
    static void addElement(){

        System.out.println(i + y + s);
    }
    static  void subElement(){

        System.out.println(i - y + s);
    }
    static void mulElements(){
        System.out.println(i * y + s);
    }
    static void divElements(){
        System.out.println(i / y + s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        StaticVariables sv = new StaticVariables();
        i = sc.nextInt();
        y = sc.nextInt();
        sc.nextLine();
        s = sc.nextLine();
        addElement();
        subElement();
        mulElements();
        divElements();



    }
}
