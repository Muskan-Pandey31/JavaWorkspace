package learn.variables.staticvariables;

public class StaticVariable {
    static int x = 10;
    int y = 20;
    public static void main(String[] args) {
        StaticVariables sv = new StaticVariables();
        x = 888;
        sv.y = 999;
        System.out.println(x + " "+ sv.y);
    }
}
