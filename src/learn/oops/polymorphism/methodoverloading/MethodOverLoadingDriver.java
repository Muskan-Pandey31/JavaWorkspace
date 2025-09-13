package learn.oops.polymorphism.methodoverloading;

public class MethodOverLoadingDriver {
    public static void main(String[] args) {
        MethodOverLoading mol = new MethodOverLoading();
        mol.name = "Muskan";
        mol.age = 23;
        mol.showDetail();
        mol.showDetail("Muskan");
        mol.showDetail(23);
        mol.showDetail("Muskan", 23);
    }
}
