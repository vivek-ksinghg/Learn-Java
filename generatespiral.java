import java.util.Scanner;

public class generatespiral {
     public static void printamat(int [][]matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();

        }
    }

    public static int[][] matrixSpiral(int n){
        int matrix[][]=new int [n][n];
        int toprow=0; int bottomrow=n-1; int leftcolm=0; int rightcolm=n-1; 
        /*
         toprow>-left to right colm
         */
        /*
         rightcolm>-top to bottom row
         */
        /*
         bottomrow>-right to left colm
         */
        /*
         leftcolm>- bottom to top row 
         */
        int current=1;
while(current<=n*n){
         //print top row
         for(int j=leftcolm;j<=rightcolm && current<=n*n;j++){
         matrix[toprow][j]=current++;
         }
         toprow++;
         //print rightcolm
         for(int i=toprow;i<=bottomrow && current<n*n;i++){
            matrix[i][rightcolm]=current++;
         }
rightcolm--;
         // print bottom row
         for(int j=rightcolm;j>=leftcolm && current<n*n;j--){
            matrix[bottomrow][j]=current++;
         }
bottomrow--;
         // print leftcolm
         for(int i=bottomrow;i>=toprow && current<n*n;i--){
            matrix[i][leftcolm]=current++;
         }
         leftcolm++;
    }
    return matrix;
}
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

       
System.out.println("enter the n");
        int n=sc.nextInt();
       
      
        int  matrix[][]= matrixSpiral(n);
        printamat(matrix);
       

    }
}
    
