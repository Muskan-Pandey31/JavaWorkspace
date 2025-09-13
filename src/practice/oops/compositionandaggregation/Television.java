package practice.oops.compositionandaggregation;

public class Television {

    String brandName;

    Television(String brandName){
        this.brandName = brandName;

    }

    PictureTube pictureTube = new PictureTube("Samsung");

    public String getBrandName(){
        return brandName;
    }

    public void hasACable(Cable cable){
        System.out.println(" Cable name: " + cable.name);
    }
}
