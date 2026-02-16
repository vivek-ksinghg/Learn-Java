import java.util.*;

class mark {
    int sum(int num1, int num2) {

        int c = num1 + num2;
        return c;

    }
}

public class method2 {
    public static void main(String[] args) {
        mark obj = new mark();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first numer:");
        int a = sc.nextInt();
        System.out.println("enter the second number:");
        int b = sc.nextInt();

        System.out.println("sum of the number is:");
        int ans = obj.sum(a, b);

        System.out.println(ans);
    }
}
