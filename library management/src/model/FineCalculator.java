

package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {
    private final double perDayRate;

    public FineCalculator(double perDayRate) {
        this.perDayRate = perDayRate; // e.g., 5.0 currency units per day
    }

    public double calculate(LocalDate dueDate, LocalDate returnDate) {
        if (returnDate == null || !returnDate.isAfter(dueDate)) return 0.0;
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return daysLate * perDayRate;
    }
}
