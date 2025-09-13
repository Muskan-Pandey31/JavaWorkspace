package practice.oops.compositionandaggregation;

public class OperatingSystem {
    String brandName;

    OperatingSystem(String brandName){
        this.brandName = brandName;

    }

    public String getBrandName(){
        return brandName;
    }
}
