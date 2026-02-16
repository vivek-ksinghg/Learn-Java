public class reversearay {
    static public void revarray(int array[],int idx,int array1[]){
        if(idx==0){
           return ; 
        }
       int currint=array[idx];
array1[idx]=currint;
System.out.println(array1[idx]);
revarray(array, idx-1, array1);
    }
    static public void main(String [] args){
        int array[]={2,4,3,5,9,1}; 
        int array1[]={};
        revarray(array,array.length-1,array1);


    }
}
