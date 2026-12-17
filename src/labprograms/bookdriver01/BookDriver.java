package labprograms.bookdriver01;
class Book {
    //instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1.Default constructor
    Book() {
        bookId = 101;
        bookName = "unknown";
        author = "unknown";
        price = 0.0;
    }

    //2.parameterized constructor(4 parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;

    }

    //3.overloaded constructor (2 parameters)
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;

    }

    //4.overloaded constructor(3 parameters)
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

//display method
    void display(){
        System.out.println("Book ID:"+ bookId);
        System.out.println("Book Name:"+bookName);
        System.out.println("Author:"+author);
        System.out.println("price:"+price);
        System.out.println("--------------------------");
    }
}
public class BookDriver {
    public static void main(String[] args) {
        //calling default constructor
        Book b1=new Book();
        //2.calling parameterized constructor(4 parameters)
        Book b2=new Book(102,"javaprogramm","james gosling",650.50);
        //3.calling overloaded constructor
        Book b3= new Book (103,"python");
        //4.calling overloaded constructor(3 parameters)
        Book b4 = new Book(104,"effective java","joshua bloch");
        //display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}
