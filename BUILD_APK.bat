@echo off
echo ========================================
echo   Building Robo Face Emotion APK
echo ========================================
echo.

cd /d "d:\internselection\Ai Face emotion"

echo Step 1: Checking Gradle Wrapper...
if not exist gradlew.bat (
    echo ERROR: Gradle wrapper not found!
    echo Please open this project in Android Studio first.
    pause
    exit /b 1
)

echo.
echo Step 2: Building Debug APK...
echo This may take 2-5 minutes on first build...
echo.

call gradlew.bat assembleDebug

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo   BUILD SUCCESSFUL!
    echo ========================================
    echo.
    echo APK Location:
    echo app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo Opening output folder...
    start "" "app\build\outputs\apk\debug"
    echo.
    echo Transfer this APK to your phone and install it!
    echo.
) else (
    echo.
    echo ========================================
    echo   BUILD FAILED!
    echo ========================================
    echo.
    echo Please open the project in Android Studio:
    echo 1. Android Studio -^> Open
    echo 2. Select: d:\internselection\Ai Face emotion
    echo 3. Wait for Gradle sync
    echo 4. Build -^> Build Bundle(s) / APK(s) -^> Build APK(s)
    echo.
)

pause
