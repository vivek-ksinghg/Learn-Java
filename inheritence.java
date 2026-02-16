
    class bc{
        int a;
    }
    class dc extends bc{
        int b;
        void set(int x ,int y){
            a=x;
            b=y;
        }
        void sum(){
            System.out.println("sum="+(a+b));
        }
    }
    public class inheritence {
    public static void main(String[] args) {
        System.out.println("hello");

        dc obj=new dc();
        obj.set(2,3);
        obj.sum();
    }
}
