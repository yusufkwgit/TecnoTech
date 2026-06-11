@echo off
echo Admin kullanici yeniden olusturuluyor...

REM Mevcut admin kullanıcısını sil
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "DELETE FROM dbo.users WHERE username = 'admin'"

REM Yeni admin kullanıcısı oluştur
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "INSERT INTO dbo.users (username, email, password, first_name, last_name, role) VALUES ('admin', 'admin@muzikdunyasi.com', 'admin123', 'Admin', 'User', 'ADMIN')"

echo Admin kullanici yeniden olusturuldu.
pause 