public class sumrecursion {
    static public int sum(int n,int add){
if (n==6) {
     System.out.println("sum of n natural number="+add);
return 0; 
    
}

add=add+n;
//System.out.println(n);
 sum(n+1,add);
 System.out.println(n);
 return 0;
    }
    static public void main(String [] args){
        int n=1;
         sum(n,0);

    }
}
