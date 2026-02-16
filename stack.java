public class stack {
    static public int calcpow(int x,int n){

        if(n==0){
            return 1;
        }
        if(x==1){
            return 1;
        }
        int xpownm=calcpow(x,n-1);
        int xpow=xpownm*x;
        return xpow;
    }
    public static void main(String[] args) {
        int x=2;int n=5;
        System.out.println(calcpow(x, n));
        
    }
}
