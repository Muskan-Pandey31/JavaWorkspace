package practice.oops.abstraction.secondexample;

abstract class Birds {

//  If abstract class have abstract and concrete method then it's called impure abstract class
    abstract void fly();
    abstract void eats();
    public void walks(){
        System.out.println("Walks on two legs");
    }
}
