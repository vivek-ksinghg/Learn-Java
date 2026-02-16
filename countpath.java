public class countpath {
    public static int path(int i,int j,int n,int m){
        if(i==n || j==m){
            return 0;
        }
        if(i==n-1 || j==m-1){
            return 1;
        }
        int rightpat=path(i+1,j,n,m);
        int downpath=path(i,j+1,n,m);
              return rightpat+downpath;     
    }
  public static void main(String args [])  {
    int n=3;
    int m=3;
    int y=path(3, 3, n, m);
    System.out.println(y);

  }
}
