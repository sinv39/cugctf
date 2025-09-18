# CUGCTF API测试脚本
# 用于测试API接口的返回值和文档对应关系

Write-Host "=== CUGCTF API测试脚本 ===" -ForegroundColor Green

# 设置基础URL
$baseUrl = "http://localhost:8001/api"

# 测试健康检查接口
Write-Host "`n1. 测试健康检查接口..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/health/check" -Method GET
    Write-Host "✓ GET /api/health/check" -ForegroundColor Green
    Write-Host "  响应格式: $($response | ConvertTo-Json -Depth 3)"
} catch {
    Write-Host "✗ GET /api/health/check - 连接失败" -ForegroundColor Red
    Write-Host "  错误: $($_.Exception.Message)"
}

# 测试服务信息接口
Write-Host "`n2. 测试服务信息接口..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/health/info" -Method GET
    Write-Host "✓ GET /api/health/info" -ForegroundColor Green
    Write-Host "  响应格式: $($response | ConvertTo-Json -Depth 3)"
} catch {
    Write-Host "✗ GET /api/health/info - 连接失败" -ForegroundColor Red
    Write-Host "  错误: $($_.Exception.Message)"
}

# 测试用户注册接口
Write-Host "`n3. 测试用户注册接口..." -ForegroundColor Yellow
$registerData = @{
    email = "test@example.com"
    username = "testuser"
    password = "password123"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/auth/register" -Method POST -Body $registerData -ContentType "application/json"
    Write-Host "✓ POST /api/auth/register" -ForegroundColor Green
    Write-Host "  响应格式: $($response | ConvertTo-Json -Depth 3)"
} catch {
    Write-Host "✗ POST /api/auth/register - 连接失败" -ForegroundColor Red
    Write-Host "  错误: $($_.Exception.Message)"
}

# 测试用户登录接口
Write-Host "`n4. 测试用户登录接口..." -ForegroundColor Yellow
$loginData = @{
    email = "test@example.com"
    password = "password123"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/auth/login" -Method POST -Body $loginData -ContentType "application/json"
    Write-Host "✓ POST /api/auth/login" -ForegroundColor Green
    Write-Host "  响应格式: $($response | ConvertTo-Json -Depth 3)"
    
    # 保存token用于后续测试
    if ($response.data -and $response.data.token) {
        $global:authToken = $response.data.token
        Write-Host "  已保存认证令牌" -ForegroundColor Cyan
    }
} catch {
    Write-Host "✗ POST /api/auth/login - 连接失败" -ForegroundColor Red
    Write-Host "  错误: $($_.Exception.Message)"
}

# 测试获取用户信息接口（需要认证）
Write-Host "`n5. 测试获取用户信息接口..." -ForegroundColor Yellow
if ($global:authToken) {
    try {
        $headers = @{
            "Authorization" = "Bearer $global:authToken"
        }
        $response = Invoke-RestMethod -Uri "$baseUrl/auth/me" -Method GET -Headers $headers
        Write-Host "✓ GET /api/auth/me" -ForegroundColor Green
        Write-Host "  响应格式: $($response | ConvertTo-Json -Depth 3)"
    } catch {
        Write-Host "✗ GET /api/auth/me - 认证失败" -ForegroundColor Red
        Write-Host "  错误: $($_.Exception.Message)"
    }
} else {
    Write-Host "✗ GET /api/auth/me - 无认证令牌" -ForegroundColor Red
}

Write-Host "`n=== 测试完成 ===" -ForegroundColor Green
Write-Host "如果看到连接失败，请确保应用已启动在 http://localhost:8001" -ForegroundColor Yellow
