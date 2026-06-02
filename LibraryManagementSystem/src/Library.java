public class Library {

    void issueBook(Book book) {

        if (book.isIssued == false) {
            book.isIssued = true;
            System.out.println(book.bookName + " issued successfully.");
        } else {
            System.out.println("Book already issued.");
        }
    }

    void returnBook(Book book) {

        if (book.isIssued == true) {
            book.isIssued = false;
            System.out.println(book.bookName + " returned successfully.");
        } else {
            System.out.println("Book was not issued.");
        }
    }
}