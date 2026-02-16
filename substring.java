public class substring {
    public static void main(String[] args) {
        String s1="hello";
        String s2="world";

        String s3=s1+" "+s2;

        System.out.println("full name ="+s3);

        System.out.println(s3.length());

        if(s1.compareTo(s2)==0){
            System.out.println("both string are equal");

        }
        else if(s1.compareTo(s2)>0){
            System.out.println("string1 is greater than string 2");
        }
    
    else if(s1.compareTo(s2)<0){
        System.out.println("string1 is less than string 2");
        
    }
System.out.println("all character");
    for(int i=0;i<s3.length();i++){
        System.out.println(s3.charAt(i));
    }
    String sentences="hii how are you";

    String name=sentences.substring(4,10);
    System.out.println("substring:"+name);


}
}