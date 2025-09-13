package learn.oops.compositionandaggregation;

public class Mobile {
    OS os = new OS("Android");

    ChipSet cs = new ChipSet("Intel");

    void hasACharger(Charger c) {
        System.out.println(c.getBrandName());
    }


    void hasACable(Cable cable){
        System.out.println(cable.getName());
    }
}
