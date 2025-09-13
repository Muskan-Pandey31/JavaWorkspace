package learn.flowcontrol.selectionstatement;

public class SwitchStatement {
    public static void main(String[] args) {

//      If several options are available then it is not recommended to use if-else we should go for switch statement.
//      Because it improves readability of the code.
        int x = 1;
        switch (x){
            case 1:
                System.out.println("Hello World");
                break;

            case 2:
                System.out.println("Hey");
                break;

            case 3:
                System.out.println("Hiii");
                break;

            default:
                System.out.println("Tata");
        }
    }
}
