@echo off
SET JAVA_HOME=C:\Program Files\Java\jdk-17
SET PATH=%JAVA_HOME%\bin;%PATH%
SET GRADLE_HOME=%TEMP%\gradle-8.4
"%GRADLE_HOME%\bin\gradle.bat" %*
