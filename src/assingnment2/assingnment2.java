package assingnment2;

import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class  assingnment2{

    // =========================================
    // Question 1:
    // Write a function to reverse a string using Stack.
    // =========================================

    public static String reverseString(String text) {

        Stack<Character> stack = new Stack<>();

        // Push each character into the stack
        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        String result = "";

        // Pop characters from the stack
        while (!stack.isEmpty()) {
            result = result + stack.pop();
        }

        return result;
    }


    // =========================================
    // Question 2:
    // Sort a stack using only another stack.
    // The smallest element will be on the top.
    // =========================================

    public static Stack<Integer> sortStack(Stack<Integer> stack) {

        Stack<Integer> tempStack = new Stack<>();

        while (!stack.isEmpty()) {

            int temp = stack.pop();

            while (!tempStack.isEmpty()
                    && tempStack.peek() < temp) {

                stack.push(tempStack.pop());
            }

            tempStack.push(temp);
        }

        return tempStack;
    }


    // =========================================
    // Question 3:
    // Reverse the order of elements in a queue.
    // =========================================

    public static void reverseQueue(Queue<Integer> queue) {

        Stack<Integer> stack = new Stack<>();

        // Move elements from queue to stack
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        // Move elements from stack to queue
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
    }


    // =========================================
    // Question 4:
    // Implement a priority queue where the
    // smallest element is dequeued first.
    // =========================================

    public static void priorityQueueExample() {

        PriorityQueue<Integer> pq =
                new PriorityQueue<>();

        // Add elements
        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        System.out.print("Dequeued elements: ");

        // Remove the smallest element first
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }

        System.out.println();
    }


    // =========================================
    // Question 5:
    // Merge two sorted queues into
    // a single sorted queue.
    // =========================================

    public static Queue<Integer> mergeQueues(
            Queue<Integer> q1,
            Queue<Integer> q2) {

        Queue<Integer> result = new LinkedList<>();

        // Compare the front elements
        while (!q1.isEmpty() && !q2.isEmpty()) {

            if (q1.peek() <= q2.peek()) {

                result.offer(q1.poll());

            } else {

                result.offer(q2.poll());
            }
        }

        // Add remaining elements from q1
        while (!q1.isEmpty()) {
            result.offer(q1.poll());
        }

        // Add remaining elements from q2
        while (!q2.isEmpty()) {
            result.offer(q2.poll());
        }

        return result;
    }


    // =========================================
    // Main method
    // Test all five questions
    // =========================================

    public static void main(String[] args) {

        // ---------- Question 1 ----------

        System.out.println("Question 1");

        String text = "Hello";

        System.out.println("Original: " + text);
        System.out.println("Reversed: "
                + reverseString(text));


        // ---------- Question 2 ----------

        System.out.println("\nQuestion 2");

        Stack<Integer> stack = new Stack<>();

        stack.push(30);
        stack.push(10);
        stack.push(40);
        stack.push(20);

        System.out.println("Before sorting: "
                + stack);

        Stack<Integer> sortedStack =
                sortStack(stack);

        System.out.print("After sorting (pop): ");

        while (!sortedStack.isEmpty()) {
            System.out.print(
                    sortedStack.pop() + " ");
        }

        System.out.println();


        // ---------- Question 3 ----------

        System.out.println("\nQuestion 3");

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println("Before reverse: "
                + queue);

        reverseQueue(queue);

        System.out.println("After reverse: "
                + queue);


        // ---------- Question 4 ----------

        System.out.println("\nQuestion 4");

        priorityQueueExample();


        // ---------- Question 5 ----------

        System.out.println("\nQuestion 5");

        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        q1.offer(1);
        q1.offer(3);
        q1.offer(5);
        q1.offer(7);

        q2.offer(2);
        q2.offer(4);
        q2.offer(6);
        q2.offer(8);

        System.out.println("Queue 1: " + q1);
        System.out.println("Queue 2: " + q2);

        Queue<Integer> merged =
                mergeQueues(q1, q2);

        System.out.println("Merged queue: "
                + merged);
    }
}