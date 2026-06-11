-- Önce role sütununun var olup olmadığını kontrol et
IF NOT EXISTS (SELECT * FROM sys.columns WHERE object_id = OBJECT_ID('dbo.users') AND name = 'role')
BEGIN
    -- Role sütununu ekle
    ALTER TABLE dbo.users ADD role VARCHAR(20) NOT NULL DEFAULT 'USER';
END

-- Admin kullanıcısını güncelle
UPDATE dbo.users SET role = 'ADMIN' WHERE username = 'admin'; 