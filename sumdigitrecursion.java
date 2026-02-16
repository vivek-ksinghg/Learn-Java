public class sumdigitrecursion {

    static public void sum(int num ,int sum){
        if(num==0){
            System.out.println("sum of digit"+sum);
            return ;
        }
        int r=num%10;
        sum=sum+r;
        sum(num/10,sum);
    }
    static public void main(String args[]){

        int n=231;
        sum(n,0);

    }
}
