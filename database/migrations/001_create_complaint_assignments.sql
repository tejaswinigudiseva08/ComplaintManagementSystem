-- Run this migration against the complaint_management database.
-- Requires existing users(user_id) and complaints(complaint_id) tables.
CREATE TABLE IF NOT EXISTS complaint_assignments (
    complaint_id BIGINT NOT NULL,
    staff_id INT NOT NULL,
    assigned_by INT NOT NULL,
    assigned_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (complaint_id),
    KEY idx_complaint_assignments_staff (staff_id),
    CONSTRAINT fk_assignment_complaint FOREIGN KEY (complaint_id)
        REFERENCES complaints(complaint_id) ON DELETE CASCADE,
    CONSTRAINT fk_assignment_staff FOREIGN KEY (staff_id)
        REFERENCES users(user_id),
    CONSTRAINT fk_assignment_admin FOREIGN KEY (assigned_by)
        REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
