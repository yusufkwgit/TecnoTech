-- Role sütununu ekle
ALTER TABLE dbo.users ADD role VARCHAR(20) NULL;

-- Varsayılan değeri ayarla
UPDATE dbo.users SET role = 'USER' WHERE role IS NULL;

-- NOT NULL kısıtlaması ekle
ALTER TABLE dbo.users ALTER COLUMN role VARCHAR(20) NOT NULL;

-- Admin kullanıcısını güncelle
UPDATE dbo.users SET role = 'ADMIN' WHERE username = 'admin'; 