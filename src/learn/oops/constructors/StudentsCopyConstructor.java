package learn.oops.constructors;

public class StudentsCopyConstructor {
    String name;
    int id;
    int age;

    public void detailOfStudents(){
        System.out.println(name);
        System.out.println(id);
        System.out.println(age);
    }

    StudentsCopyConstructor(StudentsCopyConstructor s2){
        this.name = s2.name;
        this.id = s2.id;
        this.age = s2.age;
    }

    StudentsCopyConstructor(){

    }
}
