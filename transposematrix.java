import java.util.*;
public class transposematrix {
public  static void printarr(int [][] arr){
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[i].length;j++){
            System.out.print(arr[i][j]+" ");

        }
        System.out.println();
    }

}

    public static void transposeMatrix(int [][] matrix,int r,int c){
        int newmatrix[][]=new int[c][r];


        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                newmatrix[j][i]=matrix[i][j];
            }
        }
        printarr(newmatrix);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    System.out.println("enter the row of matrix");
    int r=sc.nextInt();
    System.out.println("enter the column of matrix");
    int c=sc.nextInt();
    int arr[][]=new int[r][c];

System.out.println("enter the matrix");
    for(int i =0;i<r;i++){
       for( int j=0;j<c;j++){
        arr[i][j]=sc.nextInt();

       }
    }
    System.out.println("transpose of matrix");
transposeMatrix(arr, r, c);

        
    }
    
}
