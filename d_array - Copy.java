import java.util.Scanner;

public class d_array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] revenue = new double[7];
        double total = 0;

        System.out.println("Enter revenue for each day of the week:");
        for (int i = 0; i < 7; i++) {
            System.out.printf("Day %d: ", i + 1);
            revenue[i] = scanner.nextDouble();
            total += revenue[i];
        }

        double average = total / 7;

        System.out.println();
        System.out.printf("Total weekly revenue: %.2f%n", total);
        System.out.printf("Average daily revenue: %.2f%n", average);

        scanner.close();
    }
}
