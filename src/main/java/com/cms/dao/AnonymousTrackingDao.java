
package com.cms.dao;

import java.sql.SQLException;

import com.cms.model.AnonymousTracking;

public interface AnonymousTrackingDao {

    // Save anonymous complaint tracking details
    boolean save(AnonymousTracking tracking) throws SQLException;

    // Find anonymous complaint using tracking token
    AnonymousTracking findByToken(String trackingToken)
            throws SQLException;
}
