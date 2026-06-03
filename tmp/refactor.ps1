$content = Get-Content -Raw -Path "app\src\main\res\layout\activity_settings_new.xml"

# Replace sizes
$content = [System.Text.RegularExpressions.Regex]::Replace($content, '"(\d+)dp"', { 
    param($m) 
    if ($m.Groups[1].Value -eq '0') { 
        return '"0dp"' 
    } else { 
        return '"@dimen/_' + $m.Groups[1].Value + 'sdp"' 
    } 
})
$content = [System.Text.RegularExpressions.Regex]::Replace($content, '"(\d+)sp"', { 
    param($m) 
    return '"@dimen/_' + $m.Groups[1].Value + 'sdp"' 
})

# Remove old backgrounds
$content = $content -replace 'android:background="@drawable/bg_card_bordered"', ''
$content = $content -replace 'android:background="@drawable/bg_card_border"', ''

# Fix views that act as dividers
$content = [System.Text.RegularExpressions.Regex]::Replace($content, '(?s)<View\s+[^>]*?android:background="#E0E0E0"[^>]*?/>', '')

# Hide dividers that are required for IDs but zero out height
$content = [System.Text.RegularExpressions.Regex]::Replace($content, '(android:id="\@\+id/divider(?:SET_settings|rev_req_settings|_seq_settings|6_settings)"[^>]*?android:layout_height=)"[^"]+"', '$1"0dp" android:visibility="gone"')

# Add new backgrounds to individual cards
$content = [System.Text.RegularExpressions.Regex]::Replace($content, 'android:padding="\@dimen/_12sdp"', 'android:background="@drawable/bg_card_border"`n                    android:layout_marginBottom="@dimen/_8sdp"`n                    android:padding="@dimen/_12sdp"')

# Remove any duplicated selectableItemBackgrounds that clashed
$content = $content -replace 'android:background="\?attr/selectableItemBackground"', ''

Set-Content -Path "app\src\main\res\layout\activity_settings_new.xml" -Value $content -Encoding UTF8
