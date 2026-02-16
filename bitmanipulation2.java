import java.util.*;
public class bitmanipulation2 {

    //clear bit
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
System.out.println("enter the number");
        int num=sc.nextInt();
System.out.println("enter the position");
int pos=sc.nextInt();

int bitmask=1<<pos;
int notbitmask=~(bitmask);

int newnumber=notbitmask &num;
System.out.println(newnumber);


    }
}
