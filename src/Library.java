import java.util.*;

public class Library {
      private Map<String,Book> books=new HashMap<>();
      private Map<String, User> users= new HashMap<>();
      private List<Transaction> transactions=new ArrayList<>();
 public void addBook(Book book){
     books.put(book.getIsbn(),book);
 }
 public void addUser(User user){
     users.put(user.id,user);
 }
 public void borrowBook(String userId,String bookId ){
     User user= users.get(userId);
     Book book= books.get(bookId);
     if (user !=null && book != null && book.isAvailable()){
         book.setAvailable(false);
         user.borrowBook(book);
         transactions.add(new Transaction(UUID.randomUUID().toString(),userId,bookId,"borrow"));
         System.out.println(user.name +"borrowed"+ book.getTitle());
     } else {
         System.out.println("Borrowing failed!");
     }
 }
 public  void returnBook(String userId,String bookId){
     User user =users.get(userId);
     Book book=books.get(bookId);
     if (user !=null && book != null && !book.isAvailable()){
         book.setAvailable(true);
         user.returnBook(book);
         transactions.add(new Transaction(UUID.randomUUID().toString(), userId, bookId, "return"));
         System.out.println(user.name + "returned " + book.getTitle());
     }else {
         System.out.println("Return failed!");
     }

 }
    public void listBooks() {
        books.values().forEach(System.out::println);
    }

    public void listTransactions() {
        transactions.forEach(System.out::println);
    }

}
