
package com.cms.dao;

import java.sql.SQLException;
import java.util.List;

import com.cms.model.SlaRule;

public interface SlaRuleDao {

    // Save a new SLA rule
    boolean save(SlaRule slaRule) throws SQLException;

    // Find SLA rule for a particular category
    SlaRule findByCategoryId(int categoryId) throws SQLException;

    // Get all active SLA rules
    List<SlaRule> findAllActive() throws SQLException;

    // Update an existing SLA rule
    boolean update(SlaRule slaRule) throws SQLException;
}
