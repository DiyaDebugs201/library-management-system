package library.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class StandardFineCalculator implements FineCalculator {
    private final int finePerOverdueDay;

    public StandardFineCalculator(int finePerOverdueDay) {
        if (finePerOverdueDay < 0) {
            throw new IllegalArgumentException("Fine per day cannot be negative.");
        }
        this.finePerOverdueDay = finePerOverdueDay;
    }

    @Override
    public int calculateFine(LocalDate dueDate, LocalDate returnDate) {
        if (dueDate == null || returnDate == null) {
            throw new IllegalArgumentException("Dates cannot be null.");
        }
        if (!returnDate.isAfter(dueDate)) return 0;
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return Math.toIntExact(overdueDays * finePerOverdueDay);
    }
}
