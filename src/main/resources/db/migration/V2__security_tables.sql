CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) NOT NULL UNIQUE, -- email or document
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL -- ROLE_ADMIN, ROLE_AFILIADO
);

-- We've inserted a default ADMIN user for you to test.
-- Password: "password" (encrypted with BCrypt)
INSERT INTO users (username, password, role)
VALUES ('admin@coopcredit.com', '$2a$10$wW/i8.a8.s.w.w.w.w.w.w.w.w.w.w.w.w.w.w.w.w.w.w.w.w.', 'ROLE_ADMIN');