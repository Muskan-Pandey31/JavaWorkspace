package learn.oops.inheritance.hierarchicalinheritance;

public class HierarchicalInheritanceDriver {
    public static void main(String[] args) {
        HierarchicalInheritanceFirstChild h1 = new HierarchicalInheritanceFirstChild();
        h1.name = "Aashtha";
        h1.address ="Mumbai";
        h1.colour = "Pink";
        h1.printInfo();

        HierarchicalInheritanceSecondChild h2 = new HierarchicalInheritanceSecondChild();
        h2.name = "Radhika";
        h2.colour = "Blue";
        h2.address = "Vrindawan";
        h2.printInfo();

        HierarchicalInheritanceThirdChild h3 = new HierarchicalInheritanceThirdChild();
        h3.name = "Durga Maa";
        h3.colour = "Red";
        h3.address = "Kailash";
        h3.printInfo();
    }
}
