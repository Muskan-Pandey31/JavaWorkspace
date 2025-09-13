package learn.oops.encapsulation;

public class TightlyEncapsulatedDriver {
    public static void main(String[] args) {
        TightlyEncapsulated te = new TightlyEncapsulated();
        te.setAccountNumber(123456);
        te.setName("Ram");
        te.setDeposit(732647);
        System.out.println(" Account number: " + te.getAccountNumber() + " , " +" Name: " + te.getName() + " , " +" Deposit: " + te.getDeposit());
    }
}
