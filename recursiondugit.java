public class recursiondugit {
    static int count = 0;

    public static int digit(int n) {

        if (n > 0 && n < 9) {

            return count++;

        }

        int ans = digit(n / 10);
        count++;
        return count;

    }

    public static void main(String[] args) {
        int n = 12565;
        System.out.println("total number of digit in given number: " + digit(n));

    }
}
