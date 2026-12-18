package com.cms.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private DateUtil() {
        // Prevent object creation
    }

    // Get the current date and time
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    // Add hours to the current date and time
    public static LocalDateTime addHours(int hours) {
        return LocalDateTime.now().plusHours(hours);
    }

    // Check whether a deadline has passed
    public static boolean isDeadlinePassed(LocalDateTime deadline) {

        if (deadline == null) {
            return false;
        }

        return LocalDateTime.now().isAfter(deadline);
    }

    // Format date and time for display
    public static String formatDateTime(LocalDateTime dateTime) {

        if (dateTime == null) {
            return "";
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        return dateTime.format(formatter);
    }
}
