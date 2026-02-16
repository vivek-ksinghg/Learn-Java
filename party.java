public class party {
    public static int parti(int person) {
        if(person<=1){
            return 1;
        }
        
        //single call

        int single=parti(person-1);

      //  pair call
        int pair=(person-1) * parti(person-2);
        return single+pair;
        
    }
    public static void main(String[] args) {
        int p=4;
       int u= parti(p);
       System.out.println(u);
    }
}
