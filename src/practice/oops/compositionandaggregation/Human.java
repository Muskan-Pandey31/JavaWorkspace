package practice.oops.compositionandaggregation;

public class Human {

    Heart h = new Heart(71);

    Brain b = new Brain(100);

    Kidney k = new Kidney("Yes");


    public void hasAMobile(Mobile m){

        System.out.println(" Mobile name: " + m.getName());
    }

    public void hasATelevision(Television tv){
        System.out.println(" Television name: " + tv.brandName);
    }

    public void hasABike(Bike bike){
        System.out.println(" Bike name: " + bike.name);
    }
}
