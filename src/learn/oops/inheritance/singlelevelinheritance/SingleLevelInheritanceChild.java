package learn.oops.inheritance.singlelevelinheritance;

// Sub Class
public class SingleLevelInheritanceChild extends SingleLevelInheritanceParent {
    int rollNo = 42;
    String colour = "White";
    public void showInfo(){
        System.out.println(rollNo);
        System.out.println(colour);
    }

    @Override
    public void checkMethod() {
        super.checkMethod();
    }

}
