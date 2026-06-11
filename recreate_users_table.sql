-- Mevcut tabloyu yedekle
IF EXISTS (SELECT * FROM sys.tables WHERE name = 'users_backup')
    DROP TABLE dbo.users_backup;
SELECT * INTO dbo.users_backup FROM dbo.users;

-- Mevcut tabloyu sil
IF EXISTS (SELECT * FROM sys.tables WHERE name = 'users')
    DROP TABLE dbo.users;

-- Yeni tabloyu oluştur
CREATE TABLE dbo.users (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(200),
    role VARCHAR(20) NOT NULL DEFAULT 'USER'
);

-- Yedekten verileri geri yükle
INSERT INTO dbo.users (username, email, password, first_name, last_name, phone, address, role)
SELECT username, email, password, first_name, last_name, phone, address, 'USER'
FROM dbo.users_backup;

-- Admin kullanıcısını güncelle
UPDATE dbo.users SET role = 'ADMIN' WHERE username = 'admin'; 