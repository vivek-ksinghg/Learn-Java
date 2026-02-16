import java.util.*;
 /*limitation of this code is ,first  this code is only for two number  */
 
public class gcd {
   static public void hcf(int num1,int  num2){

    if((num1%num2)==0){
System.out.println("hcf of two numbe is:"+num2);
return ;
    }
    int s=num1%num2;
    hcf(num2,s);

   }
    static public void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter the first number");
int a=sc.nextInt();
System.out.println("enter the second number");
int b=sc.nextInt();

hcf(a,b);


    }
    
}
