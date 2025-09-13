package practice.oops.compositionandaggregation;

public class Kidney {
    String filtrationOfBlood;

    Kidney(String filtrationOfBlood){
        this.filtrationOfBlood = filtrationOfBlood;

    }

    public String getFiltrationOfBlood(){
        return filtrationOfBlood;
    }
}
