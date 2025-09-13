package learn.oops.polymorphism.pomotioninoverloading;

public class CheckPriorityDriver {
    public static void main(String[] args) {
        CheckPriority cp = new CheckPriority();
        cp.print(" Ram ");
        cp.print(new StringBuffer("Ram"));
/*       cp.print(null);

java: reference to print is ambiguous
  both method print(java.lang.String) in learn.oops.polymorphism.pomotioninoverloading.
  CheckPriorityParent and method print(java.lang.StringBuffer) in learn.oops.polymorphism.pomotioninoverloading.
  CheckPriorityParent match
 */
    }
}
