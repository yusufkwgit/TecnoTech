-- Önce mevcut tabloyu yedekleyelim
CREATE TABLE users_backup AS SELECT * FROM users;

-- Mevcut tabloyu silelim
DROP TABLE users;

-- Yeni tabloyu oluşturalım
CREATE TABLE users (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER'
);

-- Admin kullanıcısını ekleyelim
INSERT INTO users (username, email, password, role)
VALUES ('admin', 'admin@example.com', 'admin123', 'ADMIN'); 