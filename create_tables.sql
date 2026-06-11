USE SiteDB;
GO

-- Users tablosunu oluştur
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'users')
BEGIN
    CREATE TABLE users (
        id BIGINT IDENTITY(1,1) PRIMARY KEY,
        username VARCHAR(50) NOT NULL,
        email VARCHAR(100) NOT NULL,
        password VARCHAR(100) NOT NULL,
        first_name VARCHAR(50),
        last_name VARCHAR(50),
        phone VARCHAR(20),
        address VARCHAR(200)
    );
END
GO

-- Unique indexler oluştur
IF NOT EXISTS (SELECT * FROM sys.indexes WHERE name = 'UK_users_username' AND object_id = OBJECT_ID('users'))
BEGIN
    CREATE UNIQUE INDEX UK_users_username ON users(username);
END
GO

IF NOT EXISTS (SELECT * FROM sys.indexes WHERE name = 'UK_users_email' AND object_id = OBJECT_ID('users'))
BEGIN
    CREATE UNIQUE INDEX UK_users_email ON users(email);
END
GO 