package learn.oops.constructors;

public class TeacherParameterizedConstructor {
    String name;
    int id;
    int salary;

    public void printInfo(){
        System.out.println(name);
        System.out.println(id);
        System.out.println(salary);
    }

    TeacherParameterizedConstructor(String name, int id, int salary){
        this.name = name;
        this.id = id;
        this.salary = salary;

    }
}
