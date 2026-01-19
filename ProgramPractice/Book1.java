package ProgramPractice;
class Book{
    static int totalNoOfBooks; //static variable//

    String author;            //nonstatic or instance variable//
    String title;
    String isbn;
    boolean isBorrowed;

    static{
        totalNoOfBooks=0;  //static block
    } 

    {
        totalNoOfBooks++;  //object initialization
    }

    Book(String isbn, String title, String author){
        this.isbn=isbn;
        this.title=title;
        this.author=author;
    }

    Book(String isbn){
        this(isbn,"unknown" , "unknown");
    }

    static int getTotalNoOfBOOK(){
        return totalNoOfBooks;        //static method
    }

    void borrowBook(){
        if(isBorrowed){
            System.out.println("Book is already borowed");
        }else{
            this.isBorrowed=true;
            System.out.println("Enjoy the book" + this.title);

        }
    }

    void returnBook(){
        if(isBorrowed){
            this.isBorrowed= false;
            System.out.println("hope you enjoyed,please leave a review");
        }else{
            System.out.println("this book is already in the library");
        }
    }
}
public class Book1 {
    public static void main(String[] args) {
        Book designOfThings = new Book("1","Design","Author");
        Book mybook = new Book("2");
        System.out.println(Book.getTotalNoOfBOOK());
        designOfThings.borrowBook();
        mybook.borrowBook();
        designOfThings.borrowBook();
        designOfThings.returnBook();
        designOfThings.returnBook();;
        
    }
}
