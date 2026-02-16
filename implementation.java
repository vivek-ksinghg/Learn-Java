public class implementation {
    public static class Node{
        int data;
       Node next;

        Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
       Node head=null;
       Node tail=null;

        void insertAtEnd(int val){
          Node temp=new Node(val);

            if(head==null){
                head =temp;
                tail =temp;
            }
            else{
                tail.next=temp;

            }
            tail=temp;
        }

        void display(){
           Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }

        int size(){
          Node temp=head;
            int count=0;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            return count;
        }
    }

    public static void main(String[] args) {

        implementation.linkedlist ll=new implementation.linkedlist();
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        ll.insertAtEnd(0);
        // ll.insertAtEnd(3);

        System.out.println( ll.size());
        // ll.display();
        System.out.println();

        System.out.println( ll.size());
        ll.insertAtEnd(10);
        ll.display();
        System.out.println(ll.size());

    }
}
