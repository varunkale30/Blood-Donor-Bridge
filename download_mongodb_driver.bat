@echo off
REM Script to download MongoDB Java Driver
echo Downloading MongoDB Java Driver...
echo.

REM Create a lib directory if it doesn't exist
if not exist lib mkdir lib

REM Download MongoDB driver using PowerShell
powershell -Command ^
  $url = 'https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.9.0/mongodb-driver-sync-4.9.0.jar'; ^
  $output = 'lib\mongodb-driver-sync-4.9.0.jar'; ^
  (New-Object System.Net.WebClient).DownloadFile($url, $output); ^
  Write-Host 'Downloaded mongodb-driver-sync-4.9.0.jar'

powershell -Command ^
  $url = 'https://repo1.maven.org/maven2/org/mongodb/bson/4.9.0/bson-4.9.0.jar'; ^
  $output = 'lib\bson-4.9.0.jar'; ^
  (New-Object System.Net.WebClient).DownloadFile($url, $output); ^
  Write-Host 'Downloaded bson-4.9.0.jar'

echo.
echo Download complete! JARs are in the lib folder.
echo.
echo Now compile with:
echo javac -cp "lib\*" *.java
echo.
echo And run with:
echo java -cp "lib\*;." Main
