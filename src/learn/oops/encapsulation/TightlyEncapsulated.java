package learn.oops.encapsulation;

public class TightlyEncapsulated {
    private int accountNumber;
    private String name;
    private int deposit;

    public int getAccountNumber(){
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber){
        this.accountNumber = accountNumber;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getDeposit(){
        return deposit;
    }

    public void setDeposit(int deposit){
        this.deposit = deposit;
    }
}
