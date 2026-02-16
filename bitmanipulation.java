import java.util.*;
public class bitmanipulation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int pos=2;
        int bitmask=1<<pos;

        if((bitmask & n)==0){
            System.out.println("bit was zero");
        }
        else{
            System.out.println("bit was one");
        }
    }
    
}
