package demo;

import java.util.Arrays;

public class Demo {

    static int[] i;

    static int[] x = new int[6];

/*    public static void main(String[] args) { }
      is the entry point of a Java application. Here’s what each part means and why it’s used: */

       public static void main(String[] args) {

/*
🔹 public
Makes the method accessible from anywhere, including the JVM (Java Virtual Machine) which needs to call it to start your program.

🔹 static
Allows the method to be called without creating an learn.object of the class. The JVM can call it directly using the class name.

🔹 void
Means the method does not return any value.

🔹 main
This is the standard method name the JVM looks for when starting your program.

🔹 String[] args
This is for command-line arguments. You can pass inputs when you run the program.
 */

           int[] a = {1, 2, 3, 4, 5, 6};
           System.out.println(a[0]);
           a[0] = 10;
           System.out.println(a[0]);
           System.out.println(Arrays.toString(a));
           System.out.println(Arrays.toString(i));
           System.out.println(Arrays.toString(x));


    }

}
