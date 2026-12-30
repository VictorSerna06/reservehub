/*
========================================================
    Initial values
========================================================
*/

-- User Admin
INSERT INTO users(
    name, last_name, email, password
) VALUES 
    ('ADMIN', 'ReserveHub', 'admin@reservehub.com', '1234567890');

INSERT INTO user_roles (user_id, role)
    VALUES (1, 'ADMIN');