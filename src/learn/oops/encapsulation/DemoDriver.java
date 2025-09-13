package learn.oops.encapsulation;

public class DemoDriver {
    public static void main(String[] args) {
        Demo demo = new Demo();
        System.out.println(demo.getId() + " ," + demo.getName() + " , " + demo.getAge() + " , " + demo.a);
        demo.setId(1);
        demo.setName(null);
        demo.setAge(-1);
        demo.a = -1;

        System.out.println(demo.getId() + " ," + demo.getName() + " , " + demo.getAge() + " , " + demo.a);
    }
}
