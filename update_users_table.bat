@echo off
sqlcmd -S localhost -d SiteSpringBoot -i update_users_table.sql
pause 