public class alternativerecursion {
    static int seriessum(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return seriessum(n-1)-n;
        }else{
            return seriessum(n-1)+n;
        }
    }
    public static int sum(int n) {
        if (n == 0) {
            return 0;
        }

        return sum(n - 1) + n;
        

    }

    public static void main(String[] args) {
        System.out.println(seriessum(10));
    }

}
