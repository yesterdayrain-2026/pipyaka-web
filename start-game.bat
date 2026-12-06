@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion
cd /d "%~dp0"

echo.
echo  ============================================
echo   西瓜大战 Web 版 - 本地启动
echo  ============================================
echo.

rem ---------- 1. 检查 Node.js ----------
where node >nul 2>nul
if errorlevel 1 (
  echo  [错误] 没有找到 Node.js。
  echo.
  echo   这个游戏需要在本地运行一个服务，依赖 Node.js。
  echo   请打开  https://nodejs.org/  下载 LTS 版本安装，
  echo   安装完成后重新双击本文件即可。
  echo.
  echo   提示：安装时保持默认选项；装完后可能需要重开这个窗口。
  echo.
  pause
  exit /b 1
)

rem ---------- 2. 启动服务器 ----------
echo  [1/3] 启动本地服务器...
start "Pipyakas Server" /min node server.mjs --port 8235

rem ---------- 3. 等服务器真正可用 ----------
echo  [2/3] 等待服务就绪...
set /a tries=0
where curl >nul 2>nul
if errorlevel 1 goto plain_wait

:probe
set /a tries+=1
curl -sf -m 1 http://127.0.0.1:8235/healthz >nul 2>nul
if not errorlevel 1 goto ready
if %tries% geq 15 goto timeout
timeout /t 1 >nul
goto probe

:plain_wait
rem 老系统没有 curl，退回固定等待
timeout /t 3 >nul
goto ready

rem ---------- 4. 打开浏览器 ----------
:ready
echo  [3/3] 打开浏览器...
start "" "http://127.0.0.1:8235/"
echo.
echo  已启动： http://127.0.0.1:8235/
echo.
echo  · 想自己玩：在主菜单选「单机」
echo  · 想和朋友玩：进入「联机大厅」，创建房间后会生成邀请链接
echo.
echo  关闭那个最小化的 "Pipyakas Server" 窗口即可停止服务。
echo.
pause
exit /b 0

:timeout
echo.
echo  [警告] 服务启动超时（15 秒内没有响应）。
echo.
echo   请打开任务栏里那个最小化的 "Pipyakas Server" 窗口，看它报了什么错。
echo   最常见的原因是 8235 端口被别的程序占用。
echo   若确实是端口冲突，可以换个端口手动启动：
echo       node server.mjs --port 8236
echo   然后浏览器打开  http://127.0.0.1:8236/
echo.
pause
exit /b 1
