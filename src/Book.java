public class Book {

    private  String isbn ;
      private String title;
      private String author;

      private boolean isAvailable;
Book(String isbn,String title,String author){
    this.isbn=isbn;
    this.title=title;
    this.author=author;

    this.isAvailable=isAvailable;

}

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }



    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public  String toString(){
    return "[" + isbn + "]" + title + "by" + author +(isAvailable ? "(Available) " : "(Borrowed)");
    }
}
