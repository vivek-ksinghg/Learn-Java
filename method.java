import java.util.*;
public class method {

public static  void printmyname(String name) {
    System.out.println(name);
    return ;
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("what your name:");
        String name=sc.next();
       
        printmyname("my name is  "+ name);
        
    }
    
}
