package Recursionandbacktracking;

public class FibonacciRecursion {

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n; // base condition
        }
        return fibonacci(n - 1) + fibonacci(n - 2); // recursive call
    }

    public static void main(String[] args) {
        int n = 10;

        System.out.println("Fibonacci Series:");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
