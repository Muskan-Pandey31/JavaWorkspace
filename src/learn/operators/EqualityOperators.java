package learn.operators;

public class EqualityOperators {
    public static void main(String[] args) {
        System.out.println(6 == 5);
        System.out.println(31 != 21);
        System.out.println('a' == 'b');
        System.out.println("Muskan" == "Hello");
        System.out.println("Muskan" == "Muskan");

        String s = new String("Durga");
        Thread t = new Thread();
        Thread t1 = t;
        System.out.println(t == t1);
        System.out.println(t != t1);
        System.out.println(s == null);
        String r = null;
        System.out.println(r == null);
        System.out.println(null == null);
//        System.out.println(s == t); // java: incomparable types: java.lang.String and java.lang.Thread
//        System.out.println(s != t); //java: incomparable types: java.lang.String and java.lang.Thread

//        int a = 6;
//        System.out.println(a == null);
        /* java: bad operand types for binary operator '=='
  first type:  int
  second type: <nulltype> */

        String  s1=new String("ashok");
            String  s2=new  String("ashok");
            System.out.println(s1==s2);  //false because it's comparing memory addresses
            System.out.println(s1.equals(s2));  //true because it's comparing the actual content
    }

}
