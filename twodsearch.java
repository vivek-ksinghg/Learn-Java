import java.util.*;
public class twodsearch {

    static boolean matrix(int arr[][],int target){

        int n=arr.length;
        int m=arr[0].length;

        int st=0;
        int end=n*m-1;

        while(st<=end){
            int mid=(st+end)/2;

            int midel=arr[mid/m][mid%m];

            if(midel==target){
                return true;
            }if(target<midel){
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
        int [][] arr=new int[row][colm];
System.out.println("enter the elements");
        for(int i=0;i<row;i++){
            for(int j=0;j<colm;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        System.out.println("target enter");

        int target=sc.nextInt();

        System.out.println(matrix(arr, target));
        
    }

    
    
}
