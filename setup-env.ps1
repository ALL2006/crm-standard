# ========================================
# CRM 项目环境变量配置脚本
# ========================================
# 使用方法：
# 1. 根据实际安装路径修改下面的路径变量
# 2. 在 PowerShell（管理员）中执行: .\setup-env.ps1
# 3. 运行完成后重启终端使环境变量生效
# ========================================

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "CRM 项目环境变量配置" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

# ========================================
# 请根据实际安装路径修改以下变量
# ========================================
$JDK_PATH = "C:\java\jdk-13"                    # JDK 安装目录
$MAVEN_PATH = "D:\apache-maven-3.9.12"          # Maven 安装目录
$NODE_PATH = "C:\Program Files\nodejs"          # Node.js 安装目录
$MYSQL_PATH = "C:\Program Files\MySQL\MySQL Server 5.7"  # MySQL 安装目录

# 检查路径是否存在
Write-Host "`n检查安装路径..." -ForegroundColor Yellow
$pathsToCheck = @{
    "JDK" = $JDK_PATH
    "Maven" = $MAVEN_PATH
    "Node.js" = $NODE_PATH
    "MySQL" = $MYSQL_PATH
}

$allPathsExist = $true
foreach ($key in $pathsToCheck.Keys) {
    $path = $pathsToCheck[$key]
    if (Test-Path $path) {
        Write-Host "  [$key] $path - 存在" -ForegroundColor Green
    } else {
        Write-Host "  [$key] $path - 不存在，请检查路径！" -ForegroundColor Red
        $allPathsExist = $false
    }
}

if (-not $allPathsExist) {
    Write-Host "`n请修改脚本中的路径变量后重新运行！" -ForegroundColor Red
    exit 1
}

# 设置用户环境变量
Write-Host "`n配置环境变量..." -ForegroundColor Yellow

Write-Host "`n[1/4] 配置 JAVA_HOME..." -ForegroundColor Yellow
try {
    [Environment]::SetEnvironmentVariable("JAVA_HOME", $JDK_PATH, "User")
    Write-Host "  JAVA_HOME = $JDK_PATH" -ForegroundColor Green
} catch {
    Write-Host "  设置失败: $_" -ForegroundColor Red
}

Write-Host "`n[2/4] 配置 MAVEN_HOME..." -ForegroundColor Yellow
try {
    [Environment]::SetEnvironmentVariable("MAVEN_HOME", $MAVEN_PATH, "User")
    Write-Host "  MAVEN_HOME = $MAVEN_PATH" -ForegroundColor Green
} catch {
    Write-Host "  设置失败: $_" -ForegroundColor Red
}

Write-Host "`n[3/4] 配置 NODE_PATH..." -ForegroundColor Yellow
try {
    [Environment]::SetEnvironmentVariable("NODE_PATH", $NODE_PATH, "User")
    Write-Host "  NODE_PATH = $NODE_PATH" -ForegroundColor Green
} catch {
    Write-Host "  设置失败: $_" -ForegroundColor Red
}

Write-Host "`n[4/4] 添加到 PATH..." -ForegroundColor Yellow
try {
    # 获取当前 PATH
    $currentPath = [Environment]::GetEnvironmentVariable("Path", "User")

    # 添加新路径到 PATH（避免重复）
    $newPaths = @(
        "$JDK_PATH\bin",
        "$MAVEN_PATH\bin",
        "$NODE_PATH",
        "$MYSQL_PATH\bin"
    )

    foreach ($newPath in $newPaths) {
        if ($currentPath -notlike "*$newPath*") {
            $currentPath = "$newPath;$currentPath"
            Write-Host "  添加: $newPath" -ForegroundColor Green
        } else {
            Write-Host "  已存在: $newPath" -ForegroundColor Gray
        }
    }

    [Environment]::SetEnvironmentVariable("Path", $currentPath, "User")
} catch {
    Write-Host "  设置失败: $_" -ForegroundColor Red
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "环境变量配置完成！" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "接下来的步骤：" -ForegroundColor Yellow
Write-Host "  1. 关闭所有终端窗口" -ForegroundColor White
Write-Host "  2. 重新打开终端" -ForegroundColor White
Write-Host "  3. 运行以下命令验证安装：" -ForegroundColor White
Write-Host "     java -version" -ForegroundColor Cyan
Write-Host "     mvn -version" -ForegroundColor Cyan
Write-Host "     node -v" -ForegroundColor Cyan
Write-Host "     mysql --version" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
