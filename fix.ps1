$file = 't:\SFA_Product_MultipleUom_newchangedcode\app\src\main\java\com\product\sfa\customer\customeroperation\arcollection\arcollectiondetail\ArCollectionDetailNewActivity.java'
$content = Get-Content -Raw $file

# Fix missing returns after alert
$content = $content -replace 'showAlertDialog\(getResources\(\)\.getString\(R\.string\.alert\), getResources\(\)\.getString\(R\.string\.add_cash_receipt\), getResources\(\)\.getString\(R\.string\.ok\), "", "start", null\);', 'showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null); return;'
$content = $content -replace 'showAlertDialog\(getResources\(\)\.getString\(R\.string\.alert\), getResources\(\)\.getString\(R\.string\.Add_Cheque_image\), getResources\(\)\.getString\(R\.string\.ok\), "", "start", null\);', 'showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Add_Cheque_image), getResources().getString(R.string.ok), "", "start", null); return;'

# Wait! The replace above won't work well if there's multiple spaces unless regex is exact.
# Let's use simpler regex with arbitrary whitespace:
$content = $content -replace 'showAlertDialog\([^;]+,"start", null\);(\s+)\} else \{', '$'  # Wait, easier way

