import Packages.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Integer> stack=new Stack<>(5,5);

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println("Printing Stack");
        stack.printStack();
        
        System.out.println("Top Element: ");
        System.out.println(stack.getTopElement());

        System.out.println("Removing elements from stack");
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());//ERROR

        System.out.println("\nMinimum value is: "+stack.getMin());
        stack.printStack();
        System.out.println("\n");

        Stack<Double> sales=new Stack<>(0.1,3);

        sales.push(2.75);
        sales.push(3.45);
        sales.push(4.87);

        sales.printStack();



    }
}
