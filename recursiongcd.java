public class recursiongcd {
    public static int gcd(int n, int r) {
        int k = n % r;
        if (k == 0) {
            return r;
        }
        return gcd(r, k);

    }

    public static void main(String[] args) {

        int n = 20;
        int r = 90;

        System.out.println(gcd(n, r));

    }
}
