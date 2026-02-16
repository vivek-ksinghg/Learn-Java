public class reursion3 {
    //sum of n natural number
public static void add(int i, int n, int sum) {
if(i==n){
    sum+=i;
    System.out.println("sum of "+ n+ " natural number:"+sum);
    return ;
}
sum+=i;

add(i+1,n,sum);
System.out.println(i);
    
}
    public static void main(String[] args) {
        int m=5;
        int i=1;
        int sum=0;
        add(i,m,sum);
     
    }
    
}
