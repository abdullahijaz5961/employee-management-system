package com.company.ems;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class EmployeeTest {
    private static final double DELTA = 0.001;

    @Test
    void annualSalaryIsTwelveTimesMonthly() {
        assertEquals(600_000, new Employee("Ali", 50_000).calculateAnnualSalary(), DELTA);
    }

    @Test
    void bonusIsTenPercentBelowThreshold() {
        assertEquals(5_000, new Employee("Ali", 50_000).calculateBonus(), DELTA);
    }

    @Test
    void bonusIsTenPercentJustBelowThreshold() {
        assertEquals(9_999.9, new Employee("Sara", 99_999).calculateBonus(), DELTA);
    }

    @Test
    void bonusIsFifteenPercentAtThreshold() {
        assertEquals(15_000, new Employee("Sara", 100_000).calculateBonus(), DELTA);
    }

    @Test
    void bonusIsFifteenPercentAboveThreshold() {
        assertEquals(30_000, new Employee("Ahmed", 200_000).calculateBonus(), DELTA);
    }

    @Test
    void negativeSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", -1));
    }

    @Test
    void zeroSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", 0));
    }

    @Test
    void nonNumericSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", Double.NaN));
    }
}
