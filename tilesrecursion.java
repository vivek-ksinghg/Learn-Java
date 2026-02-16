public class tilesrecursion {
public static int tiles(int n ,int m) {

    //if(n==m){
     //   return 2;
    if(m>n)
    {
        return 1;
    }   
// horizontal direction
    int hori=tiles(n-1,m);
   // vertical direction
    int vert=tiles(n-m,m);
    return hori+vert;   
}
    public static void main(String[] args) {
       int path= tiles(4,4);
       System.out.println(path);
    }
    
}
