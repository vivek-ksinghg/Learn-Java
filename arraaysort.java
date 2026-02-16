import java.util.Scanner;

public class arraaysort {
    public static void printarr(int [] arr) {
        int n=arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void swap(int [] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }

    public static void sortzeroandone(int [] arr) {
        int n = arr.length;
        int zeroes = 0;
        // count zero
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                zeroes++;
            }

        }
        // 0 to zeroes-1:0,zeroes to n-1:1

        for (int i = 0; i < n; i++) {
            if (i < zeroes) {
                arr[i] = 0;
            } else {
                arr[i] = 1;

            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the size of array");
        int size = sc.nextInt();

        int arr[] = new int[size];
        System.out.println("enter the " + size + " elements");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("original array");
        printarr(arr);
        sortzeroandone(arr);
        System.out.println("sorted array");
        printarr(arr);

    }
}
