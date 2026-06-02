public class Main {

    public static void main(String[] args) {

        Book b1 = new Book(101, "Digital Electronics");

        User u1 = new User(1, "GoatAyush");

        Library library = new Library();

        System.out.println("----- BOOK DETAILS -----");
        b1.displayBook();

        System.out.println();

        System.out.println("----- USER DETAILS -----");
        u1.displayUser();

        System.out.println();

        System.out.println("----- ISSUE BOOK -----");
        library.issueBook(b1);

        System.out.println();

        System.out.println("----- RETURN BOOK -----");
        library.returnBook(b1);
    }
}