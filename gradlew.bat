@echo off
SET JAVA_HOME=C:\Program Files\Java\jdk-17
SET PATH=%JAVA_HOME%\bin;%PATH%

SET APP_HOME=%~dp0
SET CLASSPATH=%APP_HOME%gradle\wrapper\gradle-wrapper.jar

IF NOT EXIST "%APP_HOME%gradle\wrapper\gradle-wrapper.jar" (
    echo Downloading Gradle wrapper jar...
    powershell -Command "Invoke-WebRequest -Uri 'https://github.com/gradle/gradle/raw/v8.4.0/gradle/wrapper/gradle-wrapper.jar' -OutFile '%APP_HOME%gradle\wrapper\gradle-wrapper.jar'"
)

"%JAVA_HOME%\bin\java" -jar "%APP_HOME%gradle\wrapper\gradle-wrapper.jar" %*
