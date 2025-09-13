package practice.geeksforgeeks;

public class Calculator {
    public static void utility(int a, int b, int operator) {

        // write your code here
        if(operator == 1){

            System.out.println(String.valueOf(a + b));

        } else if(operator == 2){

            System.out.println(String.valueOf(a - b));

        } else if(operator == 3){

            System.out.println(String.valueOf(a * b));

        } else{

            System.out.println("Invalid Input");
        }

    }
    public static void main(String[] args) {

        utility(4,2,3);

    }
}
