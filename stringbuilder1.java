public class stringbuilder1 {
    public static void main(String[] args) {
         StringBuilder sd=new StringBuilder("belive");

         System.out.println("full string= "+sd);
System.out.println(sd.charAt(2));

         sd.setCharAt(2,'f');
         System.out.println("replace: "+sd);

         sd.insert(0, 's');
         System.out.println("insert the: "+sd);

         sd.delete(1,2);
         System.out.println("delete character: "+sd);

         StringBuilder vd=new StringBuilder("s");
         

         vd.append('e');
         vd.append('l');
         vd.append('f');

         System.out.println(vd);


    }
    
}
