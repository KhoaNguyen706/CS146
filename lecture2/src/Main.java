//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack();
        stack.push(10);
        System.out.println(stack);
        stack.push(20);
        System.out.println(stack);
        stack.push(30);
        System.out.println(stack);

        System.out.println(stack.pop());
        System.out.println(stack);
        stack.pop();
        stack.push(400);
        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack.size());
    }
}