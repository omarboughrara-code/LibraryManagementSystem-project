import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class User {
    String id;
    String name;
    List<Book> borrowedBook;

    User(String id,String name){
        this.id=id;
        this.name=name;
        this.borrowedBook=new ArrayList<>();
    }
      public  void borrowBook(Book book){
        borrowedBook.add(book);
      }
      public void returnBook(Book book){
        borrowedBook.remove(book);
      }

}
