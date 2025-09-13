package learn.object.equalsmethod;

public class Student {

    //     Default implementation:-
    public boolean equals(Object obj) {
        return this == obj;
    }

    public static void main(String[] args) {
        String s = "Hello";
        String s1 = "Hello";
        System.out.println(s.equals(s1));

//        int a = 6;
//        int b = 7;
//        System.out.println(a.equals(b));
        Student student = new Student();
        System.out.println(student.equals(true));

    }
}
