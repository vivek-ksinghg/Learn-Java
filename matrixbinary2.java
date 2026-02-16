import java.util.Scanner;

public class matrixbinary2 {

    static boolean find(int arr[][],int target){

        int n=arr.length;
        int m=arr[0].length;

        int i=0;
        int j=m-1;

        while(i<n && j>=0){

            if(arr[i][j]==target){
                return true;
            } else if(arr[i][j]<target){
                i++;
            }else{
                j--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
              Scanner sc=new Scanner(System.in);

        System.out.println("enter the row");
        int row=sc.nextInt();

        System.out.println("enter the column");
        int colm=sc.nextInt();

        int arr[][]=new int[row][colm];

        System.out.println("enter the elements");
        for(int i=0;i<row;i++){
            for(int j=0;j<colm;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter the target");
        int tar=sc.nextInt();
        System.out.println(find(arr, tar));
    }
    
}
