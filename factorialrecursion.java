public class factorialrecursion {
    static public void facto(int a,int b,int n){
if(n==1 || n==0){
    return ;
}
        int c=a+b;
        System.out.println(c);
        facto(b, c, n-1);
    }

    static public void main(String [] args){
        int a=0;
        System.out.println(a);
        int v=1;
        System.out.println(v);
        int n=10;

        facto(a, v, n-2);

    }
    
}
