package library.model;

import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final String id;
    private final Book book;
    private final Member member;
    private final LocalDate borrowedDate;
    private final LocalDate dueDate;
    private LoanStatus status;
    private LocalDate returnedDate;
    private int fine;

    public Loan(String id, Book book, Member member, LocalDate borrowedDate, int loanPeriodDays) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Loan ID cannot be blank.");
        this.book = Objects.requireNonNull(book, "Book cannot be null.");
        this.member = Objects.requireNonNull(member, "Member cannot be null.");
        this.borrowedDate = Objects.requireNonNull(borrowedDate, "Borrowed date cannot be null.");
        if (loanPeriodDays <= 0) throw new IllegalArgumentException("Loan period must be positive.");

        this.id = id.trim();
        this.dueDate = borrowedDate.plusDays(loanPeriodDays);
        this.status = LoanStatus.ACTIVE;
        this.fine = 0;
    }

    public String getId() { return id; }
    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getBorrowedDate() { return borrowedDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LoanStatus getStatus() { return status; }
    public LocalDate getReturnedDate() { return returnedDate; }
    public int getFine() { return fine; }

    public boolean isActive() { return status == LoanStatus.ACTIVE; }

    public int close(LocalDate returnDate, int calculatedFine) {
        if (!isActive()) throw new IllegalStateException("Loan has already been returned: " + id);
        Objects.requireNonNull(returnDate, "Return date cannot be null.");
        if (returnDate.isBefore(borrowedDate)) {
            throw new IllegalArgumentException("Return date cannot be before borrowed date.");
        }
        if (calculatedFine < 0) throw new IllegalArgumentException("Fine cannot be negative.");

        this.returnedDate = returnDate;
        this.fine = calculatedFine;
        this.status = LoanStatus.RETURNED;
        return fine;
    }

    @Override
    public String toString() {
        return "Loan{id='" + id + "', book='" + book.getTitle() + "', member='"
                + member.getName() + "', borrowedDate=" + borrowedDate + ", dueDate="
                + dueDate + ", status=" + status + ", returnedDate=" + returnedDate
                + ", fine=" + fine + "}";
    }
}
