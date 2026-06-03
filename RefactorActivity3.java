import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class RefactorActivity3 {
    public static void main(String[] args) throws Exception {
        File file = new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java");
        String content = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        
        // Use regex for robust replacement ignoring newlines
        // 1. Target the top of saveToDb
        content = content.replace(
            "        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();\n        dbOuter.beginTransaction();",
            ""
        );
        content = content.replace(
            "int pKey = 0;\r\n        SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);",
            "int pKey = 0;\r\n        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();\r\n        dbOuter.beginTransaction();\r\n        try {\r\n        SalesOrderHeaderTableAdapter.updateDeliveryDateDb(dbOuter,Long.parseLong(header_id), date);"
        );
        content = content.replace(
            "int pKey = 0;\n        SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);",
            "int pKey = 0;\n        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();\n        dbOuter.beginTransaction();\n        try {\n        SalesOrderHeaderTableAdapter.updateDeliveryDateDb(dbOuter,Long.parseLong(header_id), date);"
        );
        
        // 2. Middle inserts
        String[] replaces = {
            {"SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);", "SalesOrderHeaderTableAdapter.updateRemarksDb(dbOuter,Long.parseLong(header_id), Comment);"},
            {"SalesOrderHeaderTableAdapter.updateLpo(Long.parseLong(header_id), lpoNumber);", "SalesOrderHeaderTableAdapter.updateLpoDb(dbOuter,Long.parseLong(header_id), lpoNumber);"},
            {"pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);", "pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(dbOuter, chmodel);"},
            {"RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeader(chmodel);", "RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeader(dbOuter, chmodel);"},
            {"NewCollectionHeaderTableAdapter.Remove(pkey);", "NewCollectionHeaderTableAdapter.Remove(dbOuter, pkey);"},
            {"PromotionDetailQualificationTableAdapter.insertAllQualificationItems(Qualmodel);", "PromotionDetailQualificationTableAdapter.insertAllQualificationItems(dbOuter, Qualmodel);"},
            {"PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(Assignmodel);", "PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(dbOuter, Assignmodel);"},
            {"PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(lineitemmodel);", "PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(dbOuter, lineitemmodel);"},
            {"FGValueTableAdapter.insertLineItemDisc(FGValuemodel);", "FGValueTableAdapter.insertLineItemDisc(dbOuter, FGValuemodel);"},
            {"NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);", "NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(dbOuter, model);"},
            {"RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetails(model, orderdeliveryheaderid);", "RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetails(dbOuter, model, orderdeliveryheaderid);"},
            {"CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount));", "CusOrderAmtTableAdapter.updateQuotationAmount(dbOuter, customer_id, Double.parseDouble(TotalOrderAmount));"},
            {"CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));", "CusOrderAmtTableAdapter.updateOrderAmount(dbOuter, customer_id, Double.parseDouble(TotalOrderAmount));"},
            {"SalesOrderHeaderTableAdapter.deletetrxnhdr();", "SalesOrderHeaderTableAdapter.deletetrxnhdr(dbOuter);"},
            {"SalesOrderDetailTableAdapter.deletetrxndetail();", "SalesOrderDetailTableAdapter.deletetrxndetail(dbOuter);"},
            {"AssignmentQtyTableAdapter.deletetempAssignmentData();", "AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);"},
            {"LineItemDiscTableAdapter.deletePromoRangeData();", "LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);"},
            {"QualificationQtyTableAdapter.deletetempAssignmentData();", "QualificationQtyTableAdapter.deletetempAssignmentData(dbOuter);"},
            {"NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));", "NewCollectionHeaderTableAdapter.deleteCollection(dbOuter, Integer.parseInt(pkey));"}
        };
        for (String[] rep : replaces) {
            content = content.replace(rep[0], rep[1]);
        }
        
        // 3. Bottom of saveToDb
        content = content.replace(
            "                        .show();\r\n//            }",
            "                        .show();\r\n//            }\r\n            dbOuter.setTransactionSuccessful();\r\n        } catch (Exception e) {\r\n            e.printStackTrace();\r\n            android.util.Log.e(\"saveToDb\", \"Transaction failed: \" + e.getLocalizedMessage());\r\n        } finally {\r\n            if (dbOuter.inTransaction()) {\r\n                dbOuter.endTransaction();\r\n            }\r\n        }"
        );
        content = content.replace(
            "                        .show();\n//            }",
            "                        .show();\n//            }\n            dbOuter.setTransactionSuccessful();\n        } catch (Exception e) {\n            e.printStackTrace();\n            android.util.Log.e(\"saveToDb\", \"Transaction failed: \" + e.getLocalizedMessage());\n        } finally {\n            if (dbOuter.inTransaction()) {\n                dbOuter.endTransaction();\n            }\n        }"
        );
        
        Files.write(file.toPath(), content.getBytes(StandardCharsets.UTF_8));
        System.out.println("Modified OrderRequestConfirmationActivity.java cleanly");
    }
}
