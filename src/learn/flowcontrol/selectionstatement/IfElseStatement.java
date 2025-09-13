package learn.flowcontrol.selectionstatement;

public class IfElseStatement {
    public static void main(String[] args) {

//        The argument to the if statement should be Boolean by mistake if we are providing any
//        other type we will get "compile time error".

        /*int x = 0;
        if (x){
            System.out.println("Hello");
        } else {
            System.out.println("Hey");
        } */
//        java: incompatible types: int cannot be converted to boolean

//        int x = 10;
//        if (x = 20){
//            System.out.println("Hello World");
//        } else{
//            System.out.println("Tata");
//        }
//       java: incompatible types: int cannot be converted to boolean

        int x = 10;
        if(x == 20){
            System.out.println("Hello");
        } else{
            System.out.println("Hey");
        }
    }
}
