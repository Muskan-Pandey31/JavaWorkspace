package learn.variables.globalvariables;

public class CheckMethodForGlobalVariables {
    int i;
    public void printI(){
        System.out.println(i);
    }
    public static void main(String[] args) {
        CheckMethodForGlobalVariables cm = new CheckMethodForGlobalVariables();
        cm.printI();

    }
}
