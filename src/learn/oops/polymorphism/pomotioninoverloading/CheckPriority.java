package learn.oops.polymorphism.pomotioninoverloading;

public class CheckPriority {
    public void print(String s){
        System.out.println(" String is priority here: " + s);
    }

    public void print(StringBuffer s){
        System.out.println("StringBuffer is priority here" + s);
    }
}
