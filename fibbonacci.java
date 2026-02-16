public class fibbonacci {
    public static void fibbo(int []fib,int n){

        fib[0]=0;
        System.out.println(fib[0]+" ");
        fib[1]=1;
        System.out.println(fib[1]+" ");
         if(n==2){
            fib[n]=fib[n-1]+fib[n-2];
           System.out.println(n+" ");
         }

    }
    public static void main(String[] args) {
        int[]fib=new int[5];
        fibbo(fib,5);
    }
}
