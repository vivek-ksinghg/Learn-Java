import java.util.*;
public class pascalmatrix {
    public static void printarr(int [][] mat){

        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[i].length;j++){

                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static int [][] matrixpascal(int n){
        int ans[][]=new int[n][];
    for(int i=0;i<n;i++){
      ans[i]=new int[i+1];
     ans[i][0]=ans[i][i]=1;
     for(int j=1;j<i;j++){
        ans[i][j]=ans[i-1][j]+ans[i-1][j-1];

        }
  
    }
    return ans;
}
    
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        // System.out.println("enter the row of matrix");
        // int r=sc.nextInt();
        // System.out.println("enter the column of matrix");
        // int c=sc.nextInt();
System.out.println("enter thhe n");
int n=sc.nextInt();
        int [][] matrix=matrixpascal( n) ;
        // System.out.println("enter the matrix");
        // for(int i=0;i<r;i++){
        //     for(int j=0;j<c;j++){
        //         matrix[i][j]=sc.nextInt();
        //     }
        // }
        System.out.println("print pascal matrix");
printarr(matrix);

    }
}

