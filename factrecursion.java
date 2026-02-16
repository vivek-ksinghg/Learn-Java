public class factrecursion {
    //find the factorial of any number by using of recursion

    public static void facto(int fac, int product,int num) {

        if(fac==1)
        {
            product=product*1;
            System.out.println("factorial of "+num+" is ="+product);
            return ;
        }

        product=product*(fac);
        facto(fac-1,product,num);

        
    }
    public static void main(String[] args) {
        int num=5;
        int pro=1;
        
int n=num;
        facto(num,pro,num);
        
    }
    
}
