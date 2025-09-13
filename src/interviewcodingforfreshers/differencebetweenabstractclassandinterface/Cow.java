package interviewcodingforfreshers.differencebetweenabstractclassandinterface;

abstract class Cow {
    abstract void eat();

//  1. We can create constructor for abstract class

    Cow(){
        System.out.println("Cow is an animal");
    }

//  2. We can create public, private and protected methods here

    public void walk(){
        System.out.println("Cow walks");
    }

    private void talk(){
        System.out.println("Cow talks");
    }

    protected void drink(){
        System.out.println("Cow drinks");
    }

//  3. We can't create objects for abstract class
}
