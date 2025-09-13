package learn.oops.constructors;


public class StudentNonParameterizedConstructorDriver {
    public static void main(String[] args) {
        StudentNonParameterizedConstructor s = new StudentNonParameterizedConstructor();
        s.id = 1;
        s.name = "Muskan";
        s.age = 23;

        s.printInfo();
    }
}
