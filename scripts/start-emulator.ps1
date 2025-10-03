Param(
    [string]$AvdName
)

Write-Host "== Weekly Stock Scanner :: Emulator Starter =="

# Locate emulator.exe (assumes standard SDK install path or ANDROID_HOME)
$possibleRoots = @(
    $Env:ANDROID_HOME,
    $Env:ANDROID_SDK_ROOT,
    "$Env:LOCALAPPDATA\Android\Sdk"
) | Where-Object { $_ -and (Test-Path $_) } | Select-Object -Unique

if (-not $possibleRoots) { throw "Android SDK not found. Set ANDROID_HOME or ANDROID_SDK_ROOT." }

$emulatorExe = $null
foreach ($root in $possibleRoots) {
    $candidate = Join-Path $root 'emulator\emulator.exe'
    if (Test-Path $candidate) { $emulatorExe = $candidate; break }
}
if (-not $emulatorExe) { throw "Could not find emulator.exe under SDK roots." }

# List AVDs
$avdListOutput = & $emulatorExe -list-avds 2>$null
if (-not $avdListOutput) { throw "No AVDs defined. Create one via Android Studio > Device Manager." }

$avds = $avdListOutput -split "`n" | Where-Object { $_.Trim() -ne '' }

if (-not $AvdName) {
    $AvdName = $avds[0]
    Write-Host "No -AvdName supplied. Using first AVD: $AvdName"
}
elseif (-not ($avds -contains $AvdName)) {
    throw "Specified AVD '$AvdName' not found. Available: $($avds -join ', ')"
}

# Check if already running
$adb = 'adb'
$adbDevices = & $adb devices 2>$null | Select-String 'device$'
if ($adbDevices) {
    Write-Host "At least one device already running:`n$adbDevices" -ForegroundColor Yellow
}

Write-Host "Starting AVD: $AvdName"
Start-Process -FilePath $emulatorExe -ArgumentList @('-avd', $AvdName, '-netfast', '-gpu', 'auto', '-no-snapshot-load') | Out-Null

Write-Host "Waiting for emulator boot..."
$booted = $false
$timeout = (Get-Date).AddMinutes(3)
while ((Get-Date) -lt $timeout) {
    Start-Sleep -Seconds 5
    $state = & $adb shell getprop sys.boot_completed 2>$null
    if ($state -match '1') { $booted = $true; break }
}
if (-not $booted) { throw "Emulator did not boot within timeout." }
Write-Host "Emulator booted successfully." -ForegroundColor Green
