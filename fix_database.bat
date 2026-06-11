@echo off
echo Veritabani duzeltme islemi basliyor...

REM SQL Server'a baglan ve komutlari calistir
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "IF NOT EXISTS (SELECT * FROM sys.columns WHERE object_id = OBJECT_ID('dbo.users') AND name = 'role') BEGIN ALTER TABLE dbo.users ADD role VARCHAR(20) NULL; END"
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "UPDATE dbo.users SET role = 'USER' WHERE role IS NULL"
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "ALTER TABLE dbo.users ALTER COLUMN role VARCHAR(20) NOT NULL"
sqlcmd -S localhost -U sa -P 123456 -d SiteDB -Q "UPDATE dbo.users SET role = 'ADMIN' WHERE username = 'admin'"

echo Veritabani duzeltme islemi tamamlandi.
pause 