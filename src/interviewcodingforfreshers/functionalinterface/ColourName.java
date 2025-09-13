package interviewcodingforfreshers.functionalinterface;

public class ColourName implements Colour {
    @Override
    public void showInfo(String colour) {
        System.out.println(" Colour is: " + colour);
    }
}
