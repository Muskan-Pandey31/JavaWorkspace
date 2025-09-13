package learn.oops.inheritance.multilevelinheritance;

public class MultiLevelInheritanceFirstChild extends MultiLevelInheritanceParent {
    public void printInfo(){
        System.out.println(name);
        System.out.println(colour);
        System.out.println(address);

        System.out.println("Multi-level inheritance is working");
    }
}
