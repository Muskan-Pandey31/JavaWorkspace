package practice.oops.compositionandaggregation;

public class Mobile {

    String name;

    Mobile(String name){
       this.name = name;
    }

    OperatingSystem os = new OperatingSystem("mac");

    public String getName(){
        return name;
    }

    public void hasACharger(Charger charger){
        System.out.println(" Charger name: " + charger.name);
    }
}
