package learn.oops.compositionandaggregation;

public class MobileApplication {
    public static void main(String[] args) {
        Mobile m = new Mobile();
        Charger c = new Charger("Samsung");
        m.hasACharger(c);
        System.out.println(m.os.getName());
//        System.out.println("After making mobile null");
//        m = null;
//        System.out.println(c.getBrandName());
//        System.out.println(m.os.getName());
//        m.hasACharger(c);
//        System.out.println(m.os.getName());

        Cable cable = new Cable("Ambron");
        m.hasACable(cable);
        System.out.println(m.cs.getChipSetName());

    }
}
