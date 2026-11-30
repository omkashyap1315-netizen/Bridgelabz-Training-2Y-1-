package Queue.Assignment;

import java.util.Stack;

public class SortStackRecursion {

    // Sorts ascending: largest element ends up on top
    static void sortStack(Stack<Integer> stack) {
        if (stack.isEmpty()) return;
        int top = stack.pop();
        sortStack(stack);          // sort the remaining stack
        insertSorted(stack, top);  // insert popped element at correct position
    }

    private static void insertSorted(Stack<Integer> stack, int x) {
        if (stack.isEmpty() || stack.peek() <= x) {
            stack.push(x);
            return;
        }
        int top = stack.pop();
        insertSorted(stack, x);
        stack.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(30);
        stack.push(-5);
        stack.push(18);
        stack.push(14);
        stack.push(-3);

        System.out.println("Before: " + stack);
        sortStack(stack);
        System.out.println("After (bottom -> top): " + stack);
    }
}
