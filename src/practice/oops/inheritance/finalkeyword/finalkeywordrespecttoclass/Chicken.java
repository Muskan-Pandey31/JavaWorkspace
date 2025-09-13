package practice.oops.inheritance.finalkeyword.finalkeywordrespecttoclass;

// ****** We can inherit from normal class to final class ******

final class Chicken extends Birds {

    @Override
    public void walk() {
        super.walk();
    }
}
