public class power {
    static public int power(int n,int x){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 1;
        }
        int xpownm=power(n,x-1);
        int xpow=n*xpownm;
        return xpow;
    }
    static public void main(String args[]){
int x=2;
int n=5;
 int v =power(x,n);
 System.out.println(v);
    }
    
}
