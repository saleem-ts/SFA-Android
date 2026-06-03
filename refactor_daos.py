import os
import re

files_and_methods = [
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\NewCollectionHeaderTableAdapter.java", ["insertNewCollectionHeader", "Remove"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\master\RecentOrderDeliveryHeaderTableAdapter.java", ["insertNewCollectionHeader"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\PromotionDetailQualificationTableAdapter.java", ["insertAllQualificationItems"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\PromotionDetailAssignmentTableAdapter.java", ["insertAllPromotionDetailAssignmentItems"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\FGValueTableAdapter.java", ["insertLineItemDisc"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\NewCollectionDetailTableAdapter.java", ["insertAllNewCollectionReqDetails"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\master\RecentOrderDeliveryDetailTableAdapter.java", ["insertAllNewCollectionReqDetails"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\master\CusOrderAmtTableAdapter.java", ["updateQuotationAmount", "updateOrderAmount"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\SalesOrderHeaderTableAdapter.java", ["deletetrxnhdr"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\SalesOrderDetailTableAdapter.java", ["deletetrxndetail"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\AssignmentQtyTableAdapter.java", ["deletetempAssignmentData"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\LineItemDiscTableAdapter.java", ["deletePromoRangeData"]),
    (r"app\src\main\java\com\product\sfa\utils\sqlite\adapter\QualificationQtyTableAdapter.java", ["deletetempAssignmentData"])
]

def process_file(file_path, methods):
    if not os.path.exists(file_path):
        print(f"File not found: {file_path}")
        return

    with open(file_path, 'r', encoding='utf-8') as f:
        content = f.read()

    new_content = content
    for method_name in methods:
        # Regex to find the method definition: public static [return_type] methodName(args) { ... }
        # This will find the outer brace. We then manually extract it.
        pattern = r"(public\s+static\s+(?:[\w<>\[\]]+\s+)+)" + re.escape(method_name) + r"\s*\((.*?)\)\s*\{"
        matches = list(re.finditer(pattern, content))
        if not matches:
            print(f"Method not found: {method_name} in {file_path}")
            continue

        for match in matches:
            start_index = match.start()
            brace_count = 0
            in_string = False
            escape = False
            end_index = -1

            for i in range(match.end() - 1, len(content)):
                char = content[i]
                if escape:
                    escape = False
                    continue
                if char == '\\':
                    escape = True
                    continue
                if char == '"':
                    in_string = not in_string
                    continue
                
                if not in_string:
                    if char == '{':
                        brace_count += 1
                    elif char == '}':
                        brace_count -= 1
                        if brace_count == 0:
                            end_index = i + 1
                            break

            if end_index != -1:
                method_body = content[start_index:end_index]
                
                # Check if we already have the overloaded version
                if "SQLiteDatabase dbOuter" in match.group(2) or "SQLiteDatabase" in match.group(2):
                    continue

                # Prepare the overloaded method
                prefix = match.group(1)
                args = match.group(2).strip()
                if args:
                    new_args = f"SQLiteDatabase dbOuter, {args}"
                else:
                    new_args = "SQLiteDatabase dbOuter"

                overloaded_method = method_body.replace(f" {method_name}({args})", f" {method_name}({new_args})")
                
                # Remove open() / close() / beginTransaction / setTransactionSuccessful / endTransaction
                overloaded_method = re.sub(r"final\s+SQLiteDatabase\s+db\s*=\s*(?:open\(\)|DBHelper\.getWritableDatabase\(\));?", "final SQLiteDatabase db = dbOuter;", overloaded_method)
                overloaded_method = re.sub(r"SQLiteDatabase\s+db\s*=\s*(?:open\(\)|DBHelper\.getWritableDatabase\(\));?", "SQLiteDatabase db = dbOuter;", overloaded_method)
                
                overloaded_method = re.sub(r"db\.close\(\);?\s*", "", overloaded_method)
                overloaded_method = re.sub(r"db\.beginTransaction\(\);?\s*", "", overloaded_method)
                overloaded_method = re.sub(r"db\.setTransactionSuccessful\(\);?\s*", "", overloaded_method)
                overloaded_method = re.sub(r"db\.endTransaction\(\);?\s*", "", overloaded_method)
                
                # insert the overloaded method right below the original one in new_content
                new_content = new_content.replace(method_body, method_body + "\n\n" + overloaded_method)

    if new_content != content:
        with open(file_path, 'w', encoding='utf-8') as f:
            f.write(new_content)
        print(f"Updated {file_path}")

for file_path, methods in files_and_methods:
    process_file(file_path, methods)
