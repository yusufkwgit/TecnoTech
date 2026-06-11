@echo off
echo Tum kullanicilar yeniden olusturuluyor...

REM Tüm kullanıcıları sil
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "DELETE FROM dbo.users"

REM Admin kullanıcısı oluştur
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "INSERT INTO dbo.users (username, email, password, first_name, last_name, role) VALUES ('admin', 'admin@muzikdunyasi.com', 'admin123', 'Admin', 'User', 'ADMIN')"

REM Normal kullanıcı oluştur
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "INSERT INTO dbo.users (username, email, password, first_name, last_name, role) VALUES ('user', 'user@muzikdunyasi.com', 'user123', 'Normal', 'User', 'USER')"

echo Tum kullanicilar yeniden olusturuldu.
pause 