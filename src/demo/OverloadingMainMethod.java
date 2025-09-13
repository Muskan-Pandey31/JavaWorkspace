package demo;

public class OverloadingMainMethod {

    public static void main(String[] args) {
        System.out.println("This is main method");
        main(new String[]{"Hello World"}, 11);


    }

    public static void main(String[] args, int i){
        System.out.println("This is overloading main method");
    }


}
