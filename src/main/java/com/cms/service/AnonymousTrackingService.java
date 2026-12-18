
package com.cms.service;

import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.Base64;

import com.cms.dao.AnonymousTrackingDao;
import com.cms.dao.AnonymousTrackingDaoImpl;
import com.cms.model.AnonymousTracking;

public class AnonymousTrackingService {

    private AnonymousTrackingDao trackingDao;

    private static final SecureRandom RANDOM = new SecureRandom();

    public AnonymousTrackingService() {
        trackingDao = new AnonymousTrackingDaoImpl();
    }

    // Create anonymous tracking record
    public boolean createTrackingRecord(AnonymousTracking tracking)
            throws SQLException {

        if (tracking == null) {
            throw new IllegalArgumentException("Tracking record cannot be null");
        }

        if (tracking.getComplaintId() <= 0) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        // Generate a secure tracking token
        byte[] tokenBytes = new byte[32];
        RANDOM.nextBytes(tokenBytes);

        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(tokenBytes);

        tracking.setTrackingToken(token);

        return trackingDao.save(tracking);
    }

    // Find anonymous complaint using tracking token
    public AnonymousTracking trackAnonymousComplaint(String trackingToken)
            throws SQLException {

        if (trackingToken == null || trackingToken.trim().isEmpty()) {
            throw new IllegalArgumentException("Tracking token is required");
        }

        return trackingDao.findByToken(trackingToken);
    }
}
