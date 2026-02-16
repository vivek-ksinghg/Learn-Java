public class recursionfacto {
    public static int facto(int n){
        
        if(n==0){
            return 1;

        }
        
       int fac= facto(n-1);
        int ans=n*fac;
        return ans;
    }
    public static void main(String [] args){

        int n=5;
       int answer= facto(n);
       System.out.println(answer);
    } 
}
