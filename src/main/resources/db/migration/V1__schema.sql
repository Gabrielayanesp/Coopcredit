-- Affiliate Table
CREATE TABLE affiliates (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(255) NOT NULL,
                            email VARCHAR(255) NOT NULL UNIQUE,
                            document_number VARCHAR(50) NOT NULL UNIQUE,
                            salary DECIMAL(19, 2) NOT NULL,
                            affiliation_date DATE,
                            is_active BOOLEAN DEFAULT TRUE
);

-- Risk Assessment Table
CREATE TABLE risk_evaluations (
                                  id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                  score INTEGER,
                                  risk_level VARCHAR(50),
                                  detail TEXT
);

-- Credit Application Table
CREATE TABLE credit_applications (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     affiliate_id BIGINT NOT NULL,
                                     risk_evaluation_id BIGINT,
                                     amount DECIMAL(19, 2) NOT NULL,
                                     term_in_months INTEGER NOT NULL,
                                     status VARCHAR(50) NOT NULL,
                                     submission_date DATETIME,
                                     rejection_reason TEXT,
                                     CONSTRAINT fk_affiliate FOREIGN KEY (affiliate_id) REFERENCES affiliates (id),
                                     CONSTRAINT fk_risk_evaluation FOREIGN KEY (risk_evaluation_id) REFERENCES risk_evaluations (id)
);