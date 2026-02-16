 import java.util.*;
 public class switch1{
    public static void main(String args[]){
    
    Scanner sc=new Scanner(System.in);
    System.out.println("enter thr number");
        int buttom=sc.nextInt();
       
    switch(buttom){
        case 1:System.out.println("hello");
        break;
        case 2:System.out.println("namaste");
        break;
        case 3:System.out.println("bonjour");
        break;
        default:System.out.println("wrong buttom");
    }
    }
 }