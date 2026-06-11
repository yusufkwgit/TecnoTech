-- Eğer veritabanı varsa sil
IF EXISTS (SELECT * FROM sys.databases WHERE name = 'SiteDB')
BEGIN
    ALTER DATABASE SiteDB SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE SiteDB;
END
GO

-- Yeni veritabanı oluştur
CREATE DATABASE SiteDB;
GO

-- Veritabanını kullan
USE SiteDB;
GO

-- SQL Server Authentication için login oluştur (eğer yoksa)
IF NOT EXISTS (SELECT * FROM sys.server_principals WHERE name = 'sa')
BEGIN
    CREATE LOGIN sa WITH PASSWORD = '123456', DEFAULT_DATABASE = SiteDB;
END
GO

-- Kullanıcıya sysadmin rolü ver
EXEC sp_addsrvrolemember 'sa', 'sysadmin';
GO 