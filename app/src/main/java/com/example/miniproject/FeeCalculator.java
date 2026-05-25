package com.example.miniproject;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class FeeCalculator {
    public static long calculateLateFee(Date borrowDate, Date returnDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(borrowDate);
        cal.add(Calendar.DAY_OF_YEAR, 14);
        Date dueDate = cal.getTime();

        if (returnDate.after(dueDate)) {
            long diffInMillies = Math.abs(returnDate.getTime() - dueDate.getTime());
            long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
            return diffInDays * 5;
        }
        return 0;
    }
}