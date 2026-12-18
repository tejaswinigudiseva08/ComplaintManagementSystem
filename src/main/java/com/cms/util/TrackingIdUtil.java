
package com.cms.util;

import java.security.SecureRandom;

public class TrackingIdUtil {

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final SecureRandom RANDOM = new SecureRandom();

    private TrackingIdUtil() {
        // Prevent object creation
    }

    public static String generateTrackingId() {

        StringBuilder trackingId = new StringBuilder("CMS-");

        for (int i = 0; i < 12; i++) {

            int index = RANDOM.nextInt(CHARACTERS.length());

            trackingId.append(CHARACTERS.charAt(index));
        }

        return trackingId.toString();
    }
}
