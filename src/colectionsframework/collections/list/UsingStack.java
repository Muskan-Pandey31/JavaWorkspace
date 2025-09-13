package colectionsframework.collections.list;

import java.util.Stack;

public class UsingStack {
    public static void main(String[] args) {
        Stack<String> fruits = new Stack<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Carrot");
        System.out.println(fruits);
        fruits.push("Grapes");
        System.out.println(fruits);
        System.out.println(fruits.pop());
        System.out.println(fruits);
        System.out.println(fruits.peek());
        System.out.println(fruits);



        Stack<String> actions = new Stack<>();

        // User actions
        actions.push("Typed 'Hello'");
        actions.push("Typed 'World'");
        actions.push("Deleted 'World'");

        System.out.println("Current actions: " + actions);

        String lastAction = actions.pop();
        System.out.println("Undoing: " + lastAction);
        actions.push(lastAction); // Undo last action
        System.out.println("Actions after undo: " + actions);

        String abc = "Hello World";
        System.out.println(abc.hashCode());

    }
}
