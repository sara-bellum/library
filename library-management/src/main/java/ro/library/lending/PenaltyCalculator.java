package ro.library.lending;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class PenaltyCalculator {
    private static final long PENALTY_PER_DAY_IN_BANI= 200;
    static long calculatePenalty(LocalDate due,LocalDate returned) {
        if(due==null||returned==null) {
            throw new IllegalArgumentException("Due date and return date must not be null.");
        }
        long days = ChronoUnit.DAYS.between(due, returned);
        if(days<1)
            return 0;
        return PENALTY_PER_DAY_IN_BANI*days;
    }

}
