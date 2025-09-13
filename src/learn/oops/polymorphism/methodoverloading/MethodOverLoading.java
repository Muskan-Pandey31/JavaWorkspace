package learn.oops.polymorphism.methodoverloading;


// Compile Time Polymorphism
public class MethodOverLoading {
    String name;
    int age;

    public void showDetail() {
        System.out.println(name);
        System.out.println(age);
        System.out.println("Non-Parameterized method is calling");
    }

    public void showDetail(String name) {
        System.out.println(name);
        System.out.println("One Parameterized method is calling");
    }

    public void showDetail(int age) {
        System.out.println(age);
        System.out.println("One Parameterized method is calling");
    }

    public void showDetail(String name, int age) {
        System.out.println(" Name: " + name + " , " + " Age: " + age);
        System.out.println("Two Parameterized method is calling");
    }

    public String showDetail(String name, int age, String id) {
        return "";
    }
}
