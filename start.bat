@echo off
chcp 65001 > nul

echo ========================================
echo CUGCTF 快速启动脚本
echo ========================================

echo [INFO] 选择部署方式:
echo 1. 开发环境 (本地开发)
echo 2. 生产环境 (服务器部署)
echo 3. Docker环境 (容器化部署)
echo 4. 退出
echo.

set /p choice="请输入选择 (1-4): "

if "%choice%"=="1" (
    echo [INFO] 启动开发环境...
    call deploy.bat dev
) else if "%choice%"=="2" (
    echo [INFO] 启动生产环境...
    call deploy.bat prod
) else if "%choice%"=="3" (
    echo [INFO] 启动Docker环境...
    call deploy.bat docker
) else if "%choice%"=="4" (
    echo [INFO] 退出
    exit /b 0
) else (
    echo [ERROR] 无效选择
    pause
    exit /b 1
)

pause
