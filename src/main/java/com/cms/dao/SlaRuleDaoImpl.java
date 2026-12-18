
package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.cms.exceptions.DatabaseException;
import com.cms.model.SlaRule;
import com.cms.util.DBConnection;

public class SlaRuleDaoImpl implements SlaRuleDao {

    // Save a new SLA rule
    @Override
    public boolean save(SlaRule slaRule) {

        String sql = "INSERT INTO sla_rules "
                   + "(category_id, resolution_hours, is_active) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, slaRule.getCategoryId());
            ps.setInt(2, slaRule.getResolutionHours());
            ps.setBoolean(3, slaRule.isActive());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while saving SLA rule", e);
        }
    }

    // Find SLA rule using category ID
    @Override
    public SlaRule findByCategoryId(int categoryId) {

        String sql = "SELECT * FROM sla_rules "
                   + "WHERE category_id = ? AND is_active = TRUE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapSlaRule(rs);
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while finding SLA rule", e);
        }

        return null;
    }

    // Find all active SLA rules
    @Override
    public List<SlaRule> findAllActive() {

        List<SlaRule> rules = new ArrayList<>();

        String sql = "SELECT * FROM sla_rules "
                   + "WHERE is_active = TRUE "
                   + "ORDER BY sla_rule_id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rules.add(mapSlaRule(rs));
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while retrieving active SLA rules", e);
        }

        return rules;
    }

    // Update an existing SLA rule
    @Override
    public boolean update(SlaRule slaRule) {

        String sql = "UPDATE sla_rules "
                   + "SET category_id = ?, resolution_hours = ?, is_active = ? "
                   + "WHERE sla_rule_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, slaRule.getCategoryId());
            ps.setInt(2, slaRule.getResolutionHours());
            ps.setBoolean(3, slaRule.isActive());
            ps.setInt(4, slaRule.getSlaRuleId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Error while updating SLA rule", e);
        }
    }

    // Convert ResultSet into SlaRule object
    private SlaRule mapSlaRule(ResultSet rs) throws SQLException {

        SlaRule rule = new SlaRule();

        rule.setSlaRuleId(rs.getInt("sla_rule_id"));
        rule.setCategoryId(rs.getInt("category_id"));
        rule.setResolutionHours(rs.getInt("resolution_hours"));
        rule.setActive(rs.getBoolean("is_active"));

        Timestamp timestamp = rs.getTimestamp("created_at");

        if (timestamp != null) {
            rule.setCreatedAt(timestamp.toLocalDateTime());
        }

        return rule;
    }
}
