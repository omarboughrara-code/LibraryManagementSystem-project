public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Add some books static or dynamic by user
        library.addBook(new Book("B1", "1984", "George Orwell"));
        library.addBook(new Book("B2", "Le Petit Prince", "Antoine de Saint-Exupéry"));

        // Add users or by scan can add
        library.addUser(new User("U1", "Omar"));
        library.addUser(new User("U2", "Sara"));

        // Show books
        System.out.println("Books in library:");
        library.listBooks();

        // Borrow and return
        library.borrowBook("U1", "B1");
        library.returnBook("U1", "B1");

        // Transactions
        System.out.println("\nTransactions:");
        library.listTransactions();
    }
}
