package Recursionandbacktracking;

public class PrintNumbersRecursion {

    public static void printNumbers(int n) {
        if (n == 0) {
            return; // base condition
        }

        printNumbers(n - 1); // recursive call
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        int n = 5;
        printNumbers(n);
    }
}