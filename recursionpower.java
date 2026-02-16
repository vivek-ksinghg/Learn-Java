public class recursionpower {
    public static int power(int x,int n){
        if(n==0){
            return 1;

        }
        if(x==0){
            return 0;
        }
        int xpoenm=power(x,n-1);

        int xpow=x*xpoenm;
        return xpow;

    }
    public static void main(String [] args){
        int x=2;
        int n=5;

        System.out.println("x to the power n is: "+power(x,n));
  
    }
}
