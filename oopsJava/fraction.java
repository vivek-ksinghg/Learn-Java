package oopsJava;

public class fraction {
    public static class Fraction{

        int num;
        int den;
 public Fraction(int num,int den){

    this. num=num;
    this.den=den;

}
    }

    public static void main(String[] args) {
        Fraction frac1=new Fraction(3,7);

        System.out.println(frac1.num+"/"+frac1.den);
    }
    
}
