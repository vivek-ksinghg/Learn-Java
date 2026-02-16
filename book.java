public class book {
    static int totalbook;
    String title;
    String author;
    String isbn;
    boolean isborrowed;

    static{
        totalbook=0;
    }
    
    book(String isbn,String title,String author){
        this.isbn=isbn;
        this.title=title;
        this.author=author;

    }

    book(String isbn){
        this(isbn,"unknown","unknown");
    }
    static int getTotalNoOfbook(){
        return totalbook;
    }

    void borrowBook(){
        if(isborrowed){
            System.out.println("book is already borrowed");
        }else{
            this.isborrowed=true;
            System.out.println("enjoy the book");
        }
    }

    void returnBook(){
        if(isborrowed){
            this.isborrowed=false;
            System.out.println("Hope, you enjoy book.please leave a review");
        }
    

    else{
        System.out.println("this book is already in library");
    }
}
public static void main(String[] args) {
    book design=new book("1","design","Author");
    book myBook=new book("2","design","Author");
    System.out.println(book.getTotalNoOfbook());
    design.borrowBook();
    myBook.borrowBook();
    design.borrowBook();
    myBook.borrowBook();
    design.borrowBook();

}

}
