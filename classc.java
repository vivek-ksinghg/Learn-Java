
 class algebra{
    int a=10;
    int b=5;

    int sum(){
        return a+b;
    }
    int sub(){
        return a-b;

    }
    int mult(){
        return a*b;
        
    }
 } 
public class classc {
    public static void main(String[] args) {
        algebra obj=new algebra();
        int ans=obj.sum();
        System.out.println(ans);
    }
  
   
   

    
    
}
