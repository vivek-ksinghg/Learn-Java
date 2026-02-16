import java.util.*;
public class sum3{
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("enter the first number");
    int n=sc.nextInt();
    int sum=0;

    for(int i=0;i<=n;i++){
        if(i%2!=0){
sum=sum+i;
        }else{
             sum=sum-i;
        }
    }
    System .out.println(sum);

}
}