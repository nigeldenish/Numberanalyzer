import java.util.Scanner;

public class Numberanalyzer {

    // Method to calculate sum
    static int sum(int[] numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    // Method to find maximum number
    static int max(int[] numbers) {
        int highest = numbers[0];
        for (int num : numbers) {
            if (num > highest) {
                highest = num;
            }
        }
        return highest;
    }

    // Method to find minimum number
    static int min(int[] numbers) {
        int lowest = numbers[0];
        for (int num : numbers) {
            if (num < lowest) {
                lowest = num;
            }
        }
        return lowest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of values: ");
        int n = input.nextInt();

        int[] numbers = new int[n];

        // Loop to input numbers
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Display results
        System.out.println("Sum = " + sum(numbers));
        System.out.println("Maximum = " + max(numbers));
        System.out.println("Minimum = " + min(numbers));

        input.close();
    }
}
