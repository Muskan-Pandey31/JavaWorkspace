package learn.oops.constructors;


public class StudentsCopyConstructorDriver {
    public static void main(String[] args) {
        StudentsCopyConstructor s1 = new StudentsCopyConstructor();
        s1.name = "Ram";
        s1.id = 1;
        s1.age = 31;

        s1.detailOfStudents();

        StudentsCopyConstructor s2 = new StudentsCopyConstructor(s1);
        s2.detailOfStudents();
    }
}
