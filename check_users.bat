@echo off
echo Veritabani kullanicilari kontrol ediliyor...

REM Kullanıcıları listele
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "SELECT id, username, email, role FROM dbo.users"

echo.
echo Kullanici kontrolu tamamlandi.
pause 