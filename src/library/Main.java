package library;

import library.exception.LibraryException;
import library.model.Book;
import library.model.FacultyMember;
import library.model.Member;
import library.model.StudentMember;
import library.repository.BookRepository;
import library.repository.InMemoryBookRepository;
import library.service.FineCalculator;
import library.service.LibraryService;
import library.service.StandardFineCalculator;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        BookRepository bookRepository = new InMemoryBookRepository();
        FineCalculator fineCalculator = new StandardFineCalculator(10);

        LibraryService library = new LibraryService(bookRepository, fineCalculator);

        library.addBook(new Book("B101", "Clean Code", "Robert C. Martin"));
        library.addBook(new Book("B102", "Effective Java", "Joshua Bloch"));
        library.addBook(new Book("B103", "Design Patterns", "Erich Gamma and others"));

        Member student = new StudentMember("M201", "Ananya");
        Member faculty = new FacultyMember("M202", "Rahul");

        library.registerMember(student);
        library.registerMember(faculty);

        System.out.println("=== Available books ===");
        library.listBooks().forEach(System.out::println);

        try {
            System.out.println("\n=== Borrowing ===");
            var loan = library.borrowBook("B101", "M201", LocalDate.now());
            System.out.println("Created loan: " + loan);

            System.out.println("\n=== Returning after 5 days past due date ===");
            LocalDate returnDate = loan.getDueDate().plusDays(5);
            int fine = library.returnBook(loan.getId(), returnDate);
            System.out.println("Fine: Rs. " + fine);
        } catch (LibraryException exception) {
            System.out.println("Library operation failed: " + exception.getMessage());
        }

        System.out.println("\n=== Loan history ===");
        library.listLoans().forEach(System.out::println);
    }
}
