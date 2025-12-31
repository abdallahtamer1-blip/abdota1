@echo off
set JAVA_HOME=C:\Program Files\Java\jdk-25
call mvnw.cmd clean compile javafx:run > debug.log 2>&1
type debug.log
