public class laxico {
    public static void fruitssort(String[] fruit ){
        int n=fruit.length;
for(int i=0;i<n-1;i++){
    int minimum=i;
    for(int j=i+1;j<n;j++){
        
        if(fruit[j].compareTo(fruit[minimum])<0){
            minimum=j;
        }
    }

    String temp=fruit[i];
    fruit[i]=fruit[minimum];
    fruit[minimum]=temp;
}
    }
    public static void main(String[] args) {
        String [] fruits={"kiwi","apple","papaya","mango"};

        fruitssort(fruits);

        for(String val:fruits){
            System.out.print(val+" ");
        }
    }
}
