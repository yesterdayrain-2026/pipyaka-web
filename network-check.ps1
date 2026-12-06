$ErrorActionPreference = 'SilentlyContinue'
Write-Host "============================================================" -ForegroundColor Cyan
Write-Host " 西瓜大战 联机网络自检" -ForegroundColor Cyan
Write-Host "============================================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "[1] 本机 IPv6 地址（要发给朋友的那个，通常以 240 或 240e 开头）" -ForegroundColor Yellow
$addrs = Get-NetIPAddress -AddressFamily IPv6 | Where-Object { $_.IPAddress -notlike 'fe80*' -and $_.IPAddress -ne '::1' }
if ($addrs) { $addrs | Select-Object IPAddress, InterfaceAlias, PrefixOrigin | Format-Table -AutoSize | Out-String -Width 120 | Write-Host } else { Write-Host "  没找到公网 IPv6，你的网络可能没开 IPv6，见第 5 条" -ForegroundColor Red }
Write-Host ""
Write-Host "[2] 游戏服务端口 8235 是否在监听" -ForegroundColor Yellow
$c = Get-NetTCPConnection -LocalPort 8235 -State Listen
if ($c) { Write-Host "  OK：8235 正在监听，服务已经在跑" -ForegroundColor Green } else { Write-Host "  未监听：先双击 start-game.bat 启动服务，再跑本脚本" -ForegroundColor Red }
Write-Host ""
Write-Host "[3] 本机自测，先确认自己这关是通的" -ForegroundColor Yellow
Write-Host "  浏览器打开  http://[::1]:8235/"
Write-Host "  再打开      http://[本机IPv6地址]:8235/   地址要带方括号"
Write-Host "  第一个能开、第二个开不了 = 本机防火墙或路由器在挡"
Write-Host ""
Write-Host "[4] 让朋友从外网测试" -ForegroundColor Yellow
Write-Host "  手机关 WiFi、只用流量，打开  http://[你的IPv6地址]:8235/"
Write-Host "  能进大厅 = 通路 OK，可以开局；进不去看第 5 条"
Write-Host ""
Write-Host "[5] 常见挡路的三个地方" -ForegroundColor Yellow
Write-Host "  a. Windows 防火墙：高级设置 - 入站规则 - 新建规则 - 端口 - TCP 8235 - 允许"
Write-Host "  b. 路由器或光猫的 IPv6 防火墙：放行 TCP 8235，或临时调到宽松"
Write-Host "  c. 运营商跨网限速（电信↔联通）：本机改不了，只能换主机位置或改用 ZeroTier"
Write-Host ""
Write-Host "[6] 地址会变怎么办" -ForegroundColor Yellow
Write-Host "  家里 IPv6 前缀通常一两天变一次。办法：路由器开 DDNS，或每次开局前重跑本脚本抄新地址。"
Write-Host ""
