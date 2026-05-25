package com.example.miniproject;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Calendar;
import java.util.Date;

public class FeeCalculatorTest {

    @Test
    public void testLateFee_ThreeDaysOverdue() {
        Calendar cal = Calendar.getInstance();
        Date borrowDate = cal.getTime();
        cal.add(Calendar.DAY_OF_YEAR, 17);
        Date returnDate = cal.getTime();
        long fee = FeeCalculator.calculateLateFee(borrowDate, returnDate);
        assertEquals(15, fee);
    }
}