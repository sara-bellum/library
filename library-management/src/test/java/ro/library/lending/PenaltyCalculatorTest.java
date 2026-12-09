package ro.library.lending;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
class PenaltyCalculatorTest {
    @Test
    void oneDayLateCostsTwoLei() {

        // Arrange
        LocalDate due=LocalDate.of(2026,12,14);
        LocalDate returned=LocalDate.of(2026,12,15);
        // Act
        long penalty=PenaltyCalculator.calculatePenalty(due, returned);
        // Assert
        assertEquals(200L, penalty);
    }
    @Test
    void returnOnDueDateHasNoPenalty(){
        // Arrange
        LocalDate due=LocalDate.of(2026,12,14);
        LocalDate returned=LocalDate.of(2026,12,14);
        // Act
        long penalty=PenaltyCalculator.calculatePenalty(due, returned);
        // Assert
        assertEquals(0L, penalty);
    }
    @Test
    void returnBeforeDueDateHasNoPenalty(){
        // Arrange
        LocalDate due=LocalDate.of(2026,12,15);
        LocalDate returned=LocalDate.of(2026,12,12);
        // Act
        long penalty=PenaltyCalculator.calculatePenalty(due, returned);
        // Assert
        assertEquals(0L, penalty);
    }
    @Test
    void fiveDaysLateCostsTenLei(){
        // Arrange
        LocalDate due=LocalDate.of(2026,12,14);
        LocalDate returned=LocalDate.of(2026,12,19);
        // Act
        long penalty=PenaltyCalculator.calculatePenalty(due, returned);
        // Assert
        assertEquals(1000L, penalty);
    }
    @Test
    void returnInNextYearCalculatesCorrectPenalty(){
        // Arrange
        LocalDate due=LocalDate.of(2026,12,31);
        LocalDate returned=LocalDate.of(2027,1,2);
        // Act
        long penalty=PenaltyCalculator.calculatePenalty(due, returned);
        // Assert
        assertEquals(400L, penalty);
    }
}
