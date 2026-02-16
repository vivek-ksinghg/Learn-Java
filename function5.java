import java.util.*;

public class function5 {
    public static double circle(float r){
        double a;
        a=3.14*r*r;
        return a;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int b=sc.nextInt();
        System.out.println(circle(b));

    }
}
