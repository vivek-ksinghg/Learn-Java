public class swap1 {
    public static void main(String[] args) {
        int a=5;
        int b=7;
          swap( a, b);
    }
    public static void swap(int a,int b){
            a=b;
            b=a-2;
            System.out.println(a);
            System.out.println(b);
    }
}
