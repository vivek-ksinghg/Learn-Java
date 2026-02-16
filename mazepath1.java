public  class mazepath1 {

    public static int ways(int i,int j,int m,int n){
        if(i<0 || j<0){
            return 0;
        }
        if(i==m|| j==n)
{
 return 0;
}
if(i==m-1 || j==n-1)
{
 return 1;
}
        int rightpath=ways(i+1,j,m,n);
        int downpath=ways(i,j+1,m,n);
        int rightpath1=ways(i-1,j,m,n);
        int downpath1=ways(i,j-1,m,n);
    
        return downpath+rightpath+rightpath1+downpath1;  
    }
    public static void main(String [] args){
        int n=4;
        int m=4;
        System.out.println(ways(0,0, m, n));

    }
    
}
 
    

