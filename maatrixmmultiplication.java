import java.util.Scanner;

public class maatrixmmultiplication {
    public static void printarr(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){

    System.out.print(arr[i][j]+" ");
}
System.out.println();
        }
    }
    public static void multimatrix(int matrix1[][],int r1,int c1,int matrix2[][],int r2,int c2){
        int [][] multiplication=new int [r1][c2];
        if(c1!=r2){
            System.out.println("multiplication can  not possible because c1 not equal to r2");
        }
for(int i=0;i<r1;i++){
    for(int j=0;j<c2;j++){
        for(int k=0;k<c1;k++){
            multiplication[i][j]+=(matrix1[i][k]*matrix2[k][j]);
        
    }
}
      printarr(multiplication);

        }
    }
    public static void main(String [] args){
            Scanner sc=new Scanner(System.in);
System.out.println("enter the number of row1 in array");
        int r1=sc.nextInt();
        System.out.println("enter the number  of column1");
        int c1=sc.nextInt();
      
        int  arr[][]=new int[r1][c1];
       
System.out.println("enter the first matrix");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter the number of row2 in array");
        int r2=sc.nextInt();
        System.out.println("enter the number  of column2");
        int c2=sc.nextInt();
        int arr1[][]=new int[r2][c2];
System.out.println("enter the second matrix");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("print the  first matrix ");
printarr(arr);
System.out.println("print the second matrix");
printarr(arr1);

System.out.println("multiplication of both matrices:");
 multimatrix(arr, r1, c1, arr1, r2, c2);
 
    }
    
}


    
    

