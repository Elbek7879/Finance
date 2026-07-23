CREATE TABLE transactions (
                              id BIGSERIAL PRIMARY KEY,
                              user_id BIGINT NOT NULL,
                              amount NUMERIC(19, 2) NOT NULL,
                              type VARCHAR(20) NOT NULL CHECK (type IN ('DEPOSIT', 'WITHDRAWAL')),
                              description VARCHAR(500),
                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              CONSTRAINT fk_transactions_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_transactions_user_id ON transactions(user_id);
CREATE INDEX idx_transactions_created_at ON transactions(created_at);

-- Mock data
INSERT INTO transactions (user_id, amount, type, description, created_at) VALUES
                                                                              (1, 1000.00, 'DEPOSIT', 'Boshlang''ich to''ldirish', '2026-06-01 10:00:00'),
                                                                              (1, 500.00, 'DEPOSIT', 'Ish haqi', '2026-06-15 09:30:00'),
                                                                              (2, 3000.00, 'DEPOSIT', 'Boshlang''ich to''ldirish', '2026-06-05 14:20:00'),
                                                                              (2, 200.50, 'DEPOSIT', 'Bonus', '2026-07-01 11:00:00'),
                                                                              (3, 500.00, 'DEPOSIT', 'Boshlang''ich to''ldirish', '2026-06-10 08:00:00'),
                                                                              (3, 500.00, 'WITHDRAWAL', 'Xarid', '2026-07-10 16:45:00');