package learn.exceptionhandling;


import java.util.Scanner;

public class CustomException {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 no");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a > b){
            System.out.println(a - b);
        }
        else {
           throw  new Exception();

        }


    }

}
