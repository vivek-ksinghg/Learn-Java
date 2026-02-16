import java.util.Scanner;
public class SwastikaPattern {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input for rows and columns, ensuring they are odd
        System.out.println("Enter the number of rows (odd number):");
        int rows = sc.nextInt();
        System.out.println("Enter the number of columns (odd number):");
        int cols = sc.nextInt();

        if (rows % 2 == 0 || cols % 2 == 0) {
            System.out.println("Please enter only odd numbers for both rows and columns.");
        } else {
            swastika(rows, cols);
        }

        sc.close();
    }

    // Method to print the swastika pattern
    static void swastika(int rows, int cols) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // First row (top)
                if (i == 0) {
                    if (j >= cols / 2 || j == 0) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                // Upper half (left vertical and middle column)
                else if (i < rows / 2) {
                    if (j == 0 || j == cols / 2) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                // Middle row (horizontal line across the middle)
                else if (i == rows / 2) {
                    System.out.print("*");
                }
                // Lower half (middle column and right vertical)
                else if (i < rows - 1) {
                    if (j == cols / 2 || j == cols - 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                // Last row (bottom)
                else {
                    if (j == cols - 1 || j <= cols / 2) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }
    }
    
}
