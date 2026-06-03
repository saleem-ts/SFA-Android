$svgPath = "C:\Users\mrosh\Downloads\download_latest.svg"
$outPath = "app\src\main\res\drawable\ic_download_latest.png"
$content = Get-Content $svgPath -Raw
if ($content -match 'base64,([^"]+)') {
    $b64 = $matches[1]
    $bytes = [Convert]::FromBase64String($b64)
    [IO.File]::WriteAllBytes($outPath, $bytes)
    Write-Output "PNG Extracted!"
} else {
    Write-Output "No match"
}
