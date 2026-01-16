import java.util.Scanner;

/**
 * TODO: Describe what this program does
 * 
 * TODO: Change below to your name
 * @author Colin McGrath
 */
public class Averager {

    @SuppressWarnings("resource")
    public static void main(String[] args) {
        // Step 1: Create Scanner
        Scanner input = new Scanner(System.in);
        // Step 2: Prompt for A
        System.out.print("A: ");
        int a = input.nextInt();
        // Step 3: Prompt for B
        System.out.print("B: ");
        int b = input.nextInt();
        // Step 4: Prompt for C
        System.out.print("C: ");
        int c = input.nextInt();
        // Step 4: Calculate the average
        double average = (a + b + c) / 3.0;
        // Step 5: Print the average
        System.out.printf("Average: %f%n " , average);

    }
}

