
package com.cms.service;

import java.sql.SQLException;
import java.util.List;

import com.cms.dao.SlaRuleDao;
import com.cms.dao.SlaRuleDaoImpl;
import com.cms.model.SlaRule;

public class SlaRuleService {

    private SlaRuleDao slaRuleDao;

    public SlaRuleService() {
        slaRuleDao = new SlaRuleDaoImpl();
    }

    // Add a new SLA rule
    public boolean addSlaRule(SlaRule slaRule)
            throws SQLException {

        if (slaRule == null) {
            throw new IllegalArgumentException("SLA rule cannot be null");
        }

        if (slaRule.getCategoryId() <= 0) {
            throw new IllegalArgumentException("Invalid category ID");
        }

        if (slaRule.getResolutionHours() <= 0) {
            throw new IllegalArgumentException(
                    "Resolution hours must be greater than zero");
        }

        return slaRuleDao.save(slaRule);
    }

    // Get SLA rule for a category
    public SlaRule getSlaRuleByCategoryId(int categoryId)
            throws SQLException {

        if (categoryId <= 0) {
            throw new IllegalArgumentException("Invalid category ID");
        }

        return slaRuleDao.findByCategoryId(categoryId);
    }

    // Get all active SLA rules
    public List<SlaRule> getAllActiveSlaRules()
            throws SQLException {

        return slaRuleDao.findAllActive();
    }

    // Update an existing SLA rule
    public boolean updateSlaRule(SlaRule slaRule)
            throws SQLException {

        if (slaRule == null) {
            throw new IllegalArgumentException("SLA rule cannot be null");
        }

        if (slaRule.getSlaRuleId() <= 0) {
            throw new IllegalArgumentException("Invalid SLA rule ID");
        }

        if (slaRule.getCategoryId() <= 0
                || slaRule.getResolutionHours() <= 0) {
            throw new IllegalArgumentException("Invalid SLA rule details");
        }

        return slaRuleDao.update(slaRule);
    }
}
