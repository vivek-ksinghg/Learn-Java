public class recursionsumofdigit {
    public static int sum(int n){
        if(n>=0 && n<=9){
            return n;

        }

        int smallans=sum(n/10);

        int ans=smallans+n%10;
return ans;
    }
    public static void main(String [] args){

        int n=562;
      System.out.println(  sum(n));

    }
    
}
