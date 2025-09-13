package learn.object.hashcodemethod;

public class Student {
    int roll;

    @Override

    public int hashCode() {

        return roll;

    }

    public static void main(String[] args) {
        Student s = new Student();
        s.hashCode();
        System.out.println(s.roll);
    }
}
