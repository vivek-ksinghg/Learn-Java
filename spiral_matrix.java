import java.util.*;
public class spiral_matrix {
public void printMatrix(int matrix[][]){
     
    
    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[i].length;j++){
           System.out.println(matrix[i][j]+" ");

        }
        System.out.println(" ");
    }
}

public static void spiral(int matrix[][],int r,int c){
//   int count=0;
  
//   int toprow=0;
//   int bottomrow=row-1;
//   int leftcolm=0;
//   int rightcolm=colm-1;


//     while(count<row*colm){

//  // print top row                                                                 
//    for(int j=leftcolm;j<=rightcolm && count<row*colm ;j++){   
//     System.out.print(arr[toprow][j]+" ");
//     count++;
//    }
//    toprow++;

//    // print right column
//    for(int i=toprow;i<=bottomrow && count<row*colm ;i++){
//     System.out.print(arr[i][rightcolm]+" ");
//     count++;
//    }
//    rightcolm--;

     
//    // print bottom row
//    for(int j=rightcolm;j>=leftcolm && count<row*colm ;j--){
//     System.out.print(arr[bottomrow][j]+" ");
//     count++;
//    }
//   bottomrow--;
//    // print left column
//    for(int i=bottomrow;i>=toprow && count< row*colm ;i--){
//     System.out.print(arr[i][leftcolm]+" ");
//     count++;
//    }
//    leftcolm++;

//     }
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

  public static void main(String[] args) {
      
    Scanner sc= new Scanner(System.in);
    System.out.println("enter the number of row");
    int n=sc.nextInt();
    System.out.println("enter the number of column");
    int m=sc.nextInt();
    int matrix[][]=new int[n][m];

System.out.println("enter the element of matrix");

    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            matrix[i][j]= sc.nextInt();

        }
    }

    System.out.println("print the all element of matrix in spiral order");
    spiral(matrix,n,m);

  }  

}
