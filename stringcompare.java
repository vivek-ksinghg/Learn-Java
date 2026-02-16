public class stringcompare {
    public static void main(String[] args) {
        String name1="aello";
        String name2="celloghj ";
//compare
        if(name1.compareTo(name2)==0){
            System.out.println("string1 is equal to string2");
        }

        else if(name1.compareTo(name2)>0){
            System.out.println("string1 is greater than to string2");
        }
        else if(name1.compareTo(name2)<0){
            System.out.println("string1 is less than string2");
        }
        else{
            System.out.println("byee");
        }
    }
}
