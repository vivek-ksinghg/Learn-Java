import java.util.*;

public class spiralgenerat {
    public static void printmat(int [][]matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        
    }
    public static int [][] spiralgeneratemat(int n){
        int [][]matrix=new int[n][n];

        int tr=0; int lc=0; int br=n-1; int rc=n-1;
int curr=1;

while(curr<=n*n){

    for(int j=lc;j<=rc && curr<=n*n;j++){
        matrix[tr][j]=curr++;
    }

    tr++;
    for(int i=tr;i<=br && curr<n*n;i++){
        matrix[i][rc]=curr++;
    }
    rc--;
    for(int j=rc;j>=lc && curr<n*n;j--){
        matrix[br][j]=curr++;
    }
    br--;
    for(int i=br;i>=tr && curr<n*n;i--){
        matrix[i][lc]=curr++;
    }
    lc++;



}
return matrix;
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);

System.out.println("enter the n");
int n=sc.nextInt();
int ans[][]=spiralgeneratemat(n);
printmat(ans);

        
    }
}
