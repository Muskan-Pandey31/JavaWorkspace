package learn.oops.inheritance.hybridinheritance;

public class HybridInheritanceDriver {
    public static void main(String[] args) {
        HybridInheritanceFirstChild h1 = new HybridInheritanceFirstChild();
        h1.name = "Aashtha";
        h1.address ="Mumbai";
        h1.colour = "Pink";
        h1.printInfo();

        HybridInheritanceThirdChild h3 = new HybridInheritanceThirdChild();
        h3.name = "Durga Maa";
        h3.colour = "Red";
        h3.address = "Kailash";
        h3.printInfo();

    }
}
