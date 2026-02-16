import java.util.*;
public class bitmanipulation3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

         System.out.println("enter the number");
         int num=sc.nextInt();
         System.out.println("enter the position:");
         int pos=sc.nextInt();
         System.out.println("enter the operatio:");
         int ope=sc.nextInt();
//set ope , ope=1 means set and ope=0 means clear
int bitmask=1<<pos;

if(ope==1)
{
         int newnumber=bitmask | num;
         System.out.println(newnumber);
}
else{
    int newBitmask= ~(bitmask);
    int newnumber=newBitmask & num;
    System.out.println(newnumber);
}

    }
}
