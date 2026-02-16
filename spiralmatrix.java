import java.util.*;
public class spiralmatrix {
    public static void printamat(int [][]matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.println(matrix[i][j]+" ");
            }
            System.out.println();

        }
    }

        public static void matrixSpiral(int [][] matrix,int r,int c){
        int toprow=0; int bottomrow=r-1; int leftcolm=0; int rightcolm=c-1; 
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
        int totalelement=0;
while(totalelement<r*c){
         //print top row
         for(int j=leftcolm;j<=rightcolm && totalelement<r*c;j++){
            System.out.print(matrix[toprow][j]+" ");
            totalelement++;
         }
         toprow++;
         //print rightcolm
         for(int i=toprow;i<=bottomrow && totalelement<r*c;i++){
            System.out.print(matrix[i][rightcolm]+" ");
            totalelement++;
         }
rightcolm--;
         // print bottom row
         for(int j=rightcolm;j>=leftcolm && totalelement<r*c;j--){
            System.out.print(matrix[bottomrow][j]+" ");
            totalelement++;
         }
bottomrow--;
         // print leftcolm
         for(int i=bottomrow;i>=toprow && totalelement<r*c;i--){
            System.out.print(matrix[i][leftcolm]+" ");
            totalelement++;
         }
         leftcolm++;
    }
}
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

       
System.out.println("enter the number of row in matrix");
        int r1=sc.nextInt();
        System.out.println("enter the number  of column in matrix");
        int c1=sc.nextInt();
      
        int  arr[][]=new int[r1][c1];
       
System.out.println("enter the first matrix");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){

                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("spiral matrix print");
matrixSpiral(arr,r1,c1);
    }
}
