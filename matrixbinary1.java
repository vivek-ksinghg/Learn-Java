import java.util.*;
public class matrixbinary1 {
    static boolean search(int arr[][],int target){
int n=arr.length;
int m=arr[0].length;
        int st=0;
        int end=n*m-1;

        while(st<=end){
            int mid=st+(end-st)/2;

            int mid_ele=arr[mid/m][mid%m];

            if(target==mid_ele){
                return true;
            }
            else if(target<mid_ele){
                end=mid-1;
            }else{
                st=mid+1;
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
        System.out.println(search(arr, tar));
    }
}
