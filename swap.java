public class swap {
    public static void swap(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("after the swaping value of a and b");
        System.err.println("a:" + a);
        System.out.println("b:" + b);
    }

    public static void main(String[] args) {
        int a = 9;
        int b = 3;
        System.out.println("original value of a and b is");
        System.out.println("a:" + a);
        System.out.println("b:" + b);

        swap(a, b);
    }
}
