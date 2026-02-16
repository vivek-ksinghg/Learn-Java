import java.util.*;

public class matrixrotation {
    public static void printarr(int mat[][]) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void transposematrix(int[][] matrix, int r, int c) {

        for (int i = 0; i < c; i++) {
            for (int j = i; j < r; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

    }

    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

    }

    public static void rotatemat(int[][] matrix, int n) {

        transposematrix(matrix, n, n);

        for (int i = 0; i < n; i++) {
            reverse(matrix[i]);
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the row of matrix");
        int r = sc.nextInt();
        System.out.println("enter the column of matrix");
        int c = sc.nextInt();

        int[][] matrix = new int[r][c];
        System.out.println("enter the matrix");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();

            }
        }
        System.out.println("input matrix");
        printarr(matrix);

        rotatemat(matrix, c);

        System.out.println("rotation matrix");
        printarr(matrix);

    }

}
