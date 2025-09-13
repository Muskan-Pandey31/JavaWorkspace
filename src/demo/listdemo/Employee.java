package demo.listdemo;

public class Employee {
    private String name;
    private String lastName;
    private int salary;

    Employee(String name, String lastName, int salary){
        this.name = name;
        this.lastName = lastName;
        this.salary = salary;

    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getSalary(){
        return salary;

    }

    public void setSalary(int salary){
        this.salary = salary;
    }
}
