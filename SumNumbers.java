import java.util.Scanner;

public class SumNumbers {
    public static void main(String[] args) {
        // Create a Scanner object to read input from user
        Scanner scanner = new Scanner(System.in);
        
        // Ask user for the value of n
        System.out.print("Enter a number (n) to sum from 1 to n: ");
        int n = scanner.nextInt();
        
        // Method 1: Using iteration
        int iterativeSum = 0;
        for (int i = 1; i <= n; i++) {
            iterativeSum += i;
        }
        
        // Method 2: Using Gauss's formula: sum = n * (n + 1) / 2
        int gaussSum = (n * (n + 1)) / 2;
        
        // Display the results
        System.out.println("\nResults:");
        System.out.println("Method 1 - Sum using iteration: " + iterativeSum);
        System.out.println("Method 2 - Sum using Gauss's formula [n * (n + 1) / 2]: " + gaussSum);
        
        // Close the scanner
        scanner.close();
    }
}
