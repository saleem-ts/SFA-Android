$content = Get-Content -Raw -Path "app\src\main\res\layout\activity_settings_new.xml"
$content = $content.Replace("``n", "`r`n")
Set-Content -Path "app\src\main\res\layout\activity_settings_new.xml" -Value $content -Encoding UTF8
