import java.util.*;

public class twodarray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the row:");
        int row = sc.nextInt();
        System.out.println("enter the column:");
        int column = sc.nextInt();

        int[][] arr = new int[row][column];

        for (int i = 1; i <= row; i++) {
            for (int j = 0; j < column; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter the searchable number");
        int num = sc.nextInt();

        for (int i = 1; i <= row; i++) {
            for (int j = 0; j < column; j++) {

                if (arr[i][j] == num) {
                    System.out.println("find element at row " + i + " and" + "column " + j);
                }

            }

        }
    }
}
