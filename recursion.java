public class recursion {
    public static void print(int n)
    {
        if(n==0)
        {
        return;
        }
        System.out.println(n);
        print(n-1);
    }
    public static void main(String[] args) {
        int a=5;
    print(a);
    }
    
}
