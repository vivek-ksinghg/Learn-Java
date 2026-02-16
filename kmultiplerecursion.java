import java.util.*;
public class kmultiplerecursion {
    public static void multi(int k,int n){
        if(n==0){
            return;
        }

        multi(k,n-1);
        System.out.println(n*k);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int k=sc.nextInt();
        int n=sc.nextInt();
        
        multi(k, n);
    }
}
