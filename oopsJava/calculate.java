package oopsJava;

public class calculate {

    public static void change(int n){
 n+=40;
 System.out.println("inside="+n);
    }
    public static void main(String args[])
    {
        // int a,b,cal,did;
        // a=10;
        // b=5;
        // cal=a*b/a-b;
        // did=(a*b)/(a-b);
        // System .out.println(cal);
        // System.out.println(did);
        int v=20;
        System.out.println("original="+v);

        change(v);
        System.out.println("new="+v);



    }
    
}
