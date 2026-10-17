package library.service;

import library.exception.BookNotAvailableException;
import library.exception.BorrowingLimitExceededException;
import library.exception.LibraryException;
import library.exception.LoanNotFoundException;
import library.model.Book;
import library.model.Loan;
import library.model.Member;
import library.repository.BookRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class LibraryService {
    private static final int LOAN_PERIOD_DAYS = 14;

    private final BookRepository bookRepository;
    private final FineCalculator fineCalculator;
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final Map<String, Loan> loans = new LinkedHashMap<>();

    public LibraryService(BookRepository bookRepository, FineCalculator fineCalculator) {
        if (bookRepository == null || fineCalculator == null) {
            throw new IllegalArgumentException("Repository and fine calculator are required.");
        }
        this.bookRepository = bookRepository;
        this.fineCalculator = fineCalculator;
    }

    public void addBook(Book book) {
        if (bookRepository.findById(book.getId()).isPresent()) {
            throw new LibraryException("A book with ID " + book.getId() + " already exists.");
        }
        bookRepository.save(book);
    }

    public void registerMember(Member member) {
        if (member == null) throw new IllegalArgumentException("Member cannot be null.");
        if (members.containsKey(member.getId())) {
            throw new LibraryException("A member with ID " + member.getId() + " already exists.");
        }
        members.put(member.getId(), member);
    }

    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    public List<Loan> listLoans() {
        return new ArrayList<>(loans.values());
    }

    public Loan borrowBook(String bookId, String memberId, LocalDate borrowedDate) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new LibraryException("Book not found: " + bookId));
        Member member = members.get(memberId);
        if (member == null) throw new LibraryException("Member not found: " + memberId);
        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Book is not available: " + bookId);
        }

        long activeLoans = loans.values().stream()
                .filter(Loan::isActive)
                .filter(loan -> loan.getMember().getId().equals(memberId))
                .count();

        if (activeLoans >= member.getBorrowingLimit()) {
            throw new BorrowingLimitExceededException(
                    member.getName() + " has reached the borrowing limit of "
                            + member.getBorrowingLimit() + ".");
        }

        Loan loan = new Loan(UUID.randomUUID().toString(), book, member,
                borrowedDate, LOAN_PERIOD_DAYS);
        book.markBorrowed();
        loans.put(loan.getId(), loan);
        return loan;
    }

    public int returnBook(String loanId, LocalDate returnDate) {
        Loan loan = loans.get(loanId);
        if (loan == null) throw new LoanNotFoundException("Loan not found: " + loanId);
        if (!loan.isActive()) throw new LibraryException("Loan has already been returned: " + loanId);

        int fine = fineCalculator.calculateFine(loan.getDueDate(), returnDate);
        loan.close(returnDate, fine);
        loan.getBook().markReturned();
        return fine;
    }
}
