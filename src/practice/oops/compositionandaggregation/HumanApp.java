package practice.oops.compositionandaggregation;

public class HumanApp {
    public static void main(String[] args) {
        Human h1 = new Human();
        Mobile m = new Mobile("Apple");
        Television tv = new Television("Samsung");
        Bike bike = new Bike("apache");
        Cable cable = new Cable("Samsung");
        Charger charger = new Charger("Apple");

        System.out.println("***These are aggregation***");


        h1.hasAMobile(m);
        m.hasACharger(charger);
        h1.hasATelevision(tv);
        tv.hasACable(cable);
        h1.hasABike(bike);

        System.out.println("***These are composition***");


        System.out.println(" Heart beats: " + h1.h.beats);
        System.out.println(" Brain is processing: " + h1.b.process);
        System.out.println(" Kidney is working: " + h1.k.filtrationOfBlood);
        System.out.println(" Operating System name: " + m.os.brandName);
        System.out.println(" Picture Tube brand name: " + tv.pictureTube.name);


//        h1 = null; // Here we destroy the container
//        System.out.println(m.getName()); // This is aggregation
//      System.out.println(h.getBeats);  // Impossible because of composition
    }
}
