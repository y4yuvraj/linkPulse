CREATE TABLE url_mapping (
                             id BIGSERIAL PRIMARY KEY,
                             long_url TEXT NOT NULL,
                             short_code VARCHAR(255) UNIQUE,
                             created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);