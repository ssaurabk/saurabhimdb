@echo off
REM Production Environment Startup Script for Windows

echo Starting saurabhimdb in Production Mode...

REM Set environment variables
set SPRING_PROFILES_ACTIVE=prod
set SPRING_CONFIG_LOCATION=classpath:/,file:./config/

REM Database configuration is now hardcoded in properties files

REM Admin credentials
set ADMIN_USERNAME=%ADMIN_USERNAME%
if "%ADMIN_USERNAME%"=="" set ADMIN_USERNAME=admin
set ADMIN_PASSWORD=%ADMIN_PASSWORD%
if "%ADMIN_PASSWORD%"=="" set ADMIN_PASSWORD=admin123

REM Set JVM options for production
set JAVA_OPTS=-Xms1024m -Xmx2048m -Dspring.profiles.active=prod -Dspring.config.location=classpath:/,file:./config/

REM Start the application
java %JAVA_OPTS% -jar target\saurabhimdb.war

echo Application started in production mode.
echo Application available at: http://localhost:8080
pause
