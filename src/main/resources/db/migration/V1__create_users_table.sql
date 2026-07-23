CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       full_name VARCHAR(255) NOT NULL,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       balance NUMERIC(19,2) NOT NULL DEFAULT 0.00,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_email ON users(email);

-- Mock data (barcha foydalanuvchilarning paroli: "password123")
INSERT INTO users (full_name, email, password, balance) VALUES
                                                            ('Aziz Karimov', 'aziz.karimov@example.com', '$2b$10$vNjhiT.Y52kAosGs5FhuuOCEIt5YciT8IV54LphVidXhoJsheWdcO', 1500.00),
                                                            ('Dilnoza Yusupova', 'dilnoza.yusupova@example.com', '$2b$10$vNjhiT.Y52kAosGs5FhuuOCEIt5YciT8IV54LphVidXhoJsheWdcO', 3200.50),
                                                            ('Sardor Toshev', 'sardor.toshev@example.com', '$2b$10$vNjhiT.Y52kAosGs5FhuuOCEIt5YciT8IV54LphVidXhoJsheWdcO', 0.00);