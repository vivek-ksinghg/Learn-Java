import java.util.*;
public class sumodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        System.out.println("enter the number:");
        int s=sc.nextInt();
int n=0;
        for(int i=1;i<=s;i++){
if(i%2!=0){
    n=n+i;
}
        }
System.out.println("sum of odd number="+n);



        
    }
    
}
