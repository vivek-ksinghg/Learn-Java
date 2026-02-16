public class recursionfrogjump {
    public static int best(int[] h,int n,int idx){
if(n-1==idx){
    return 0;
}
        int opt1= best(h, n, idx+1)+Math.abs(h[idx+1]-h[idx]);
        if(n-2==idx){
return opt1;
        }

        int opt2=best(h, n, idx+2)+Math.abs(h[idx+1]-h[idx]);

        return Math.min(opt1,opt2);
    }

    public static void main(String [] args){

        int h[]={10,30,40,20};
        
      System.out.println("minimum cost= " +best(h, 4, 0));

    }

}
