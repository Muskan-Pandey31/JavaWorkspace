package learn.oops.inheritance.hierarchicalinheritance;

public class HierarchicalInheritanceThirdChild extends HierarchicalInheritanceParent {
    public void printInfo(){
        System.out.println("Third subclass");
        System.out.println(name);
        System.out.println(colour);
        System.out.println(address);
        System.out.println("Hierarchical inheritance is working");
    }
}
