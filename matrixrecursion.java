public class matrixrecursion {
    public static int matrix(int i,int j,int n,int m){
if(i==m || j==n){
    return 0;
}
        if(i==m-1 && j==n-1)
        {
return 1;
        }
        // right direction
        int rightpath=matrix(i+1,j,n,m);
     //   downwards direction
        int downpath=matrix(i,j+1,n,m);

return rightpath+downpath;

    }
    public static void main(String[] args) {
        int n=3;
        int m=3;

        int totalpath=matrix(0,0,n,m);
        System.out.println(totalpath);
    }
    
}
