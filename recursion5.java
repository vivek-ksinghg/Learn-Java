public class recursion5 {
//calculate poer
    public static int calcpow(int x,int n) {
        if(n==0){
            return 1;
        }
        if(x==1){
            return 0;
        }
        int xpownm1=calcpow(x,n-1);
        int xpow=x*xpownm1;
        return xpow;
        
    }
    public static void main(String[] args) {
        int x=2;
        int n=5;
        int ans=calcpow(x,n);
        System.out.println(ans);
        
    }
    
}
