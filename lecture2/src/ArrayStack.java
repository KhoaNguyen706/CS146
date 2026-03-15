

public class ArrayStack {
    private int[] stack;
    public ArrayStack(){
        this.stack = new int[10];
    }
    private int counter = 0 ;
    public void push(int x){
        stack[counter] = x;
        counter++;
    }
    public int peek(){
        return stack[counter-1];
    }
    public int pop(){

        return stack[counter--];
    }

    public int size(){
        return counter;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < counter; i++) {
            sb.append(stack[i]);
            if (i < counter - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

}
