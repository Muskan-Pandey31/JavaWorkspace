package practice.oops.interfaces.birdsexample;


// If we don't want to implement interface method then we have to implements that interface in the abstract class.
abstract class Crow implements Birds {

    public void run(){
        System.out.println("Crow is running");
    }
}
