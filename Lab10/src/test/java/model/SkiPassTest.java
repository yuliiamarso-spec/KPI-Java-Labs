package model;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SkiPassTest {

    @Test
    void testBlockPass() {

        SeasonalSkiPass testPass = new SeasonalSkiPass(
                1,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2027, 3, 31))
                ;
        testPass.block();
        assertTrue(testPass.isBlocked());
    }

    @Test
    void testExpiredPass() {
        WeekdaySkiPass testPass = new WeekdaySkiPass(
                1,
                LocalDate.now().minusDays(30),
                LocalDate.now().minusDays(1),
                10,
                null,
                null
        );
        assertFalse(testPass.isValid());
    }

    @Test
    void testValidPass() {
        SeasonalSkiPass testPass = new SeasonalSkiPass(
                1,
                LocalDate.now().minusDays(10),
                LocalDate.now().plusDays(30)
        );
        assertTrue(testPass.isValid());
    }

    @Test
    void testDecrementRides() {
        WeekdaySkiPass testPass = new WeekdaySkiPass(
                1,
                LocalDate.now(),
                null,
                10,
                null,
                null
        );
        testPass.decrementRides();
        assertEquals(9, testPass.getRemainingRides());
    }

    @Test
    void testNoRemainingRides() {
        WeekendSkiPass testPass = new WeekendSkiPass(
                1,
                LocalDate.now(),
                null,
                0,
                null,
                null
        );
        assertFalse(testPass.isValid());
    }
}
