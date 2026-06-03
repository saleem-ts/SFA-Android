import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class RefactorActivity {
    public static void main(String[] args) throws Exception {
        File file = new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java");
        String content = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        
        // 1. Top of saveToDb
        content = content.replace(
            "int batchinsert = 0;\n        SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);\n        SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);\n        SalesOrderHeaderTableAdapter.updateLpo(Long.parseLong(header_id), lpoNumber);",
            "int batchinsert = 0;\n        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(OrderRequestConfirmationActivity.this).getWritableDatabase();\n        dbOuter.beginTransaction();\n        try {\n        SalesOrderHeaderTableAdapter.updateDeliveryDate(dbOuter, Long.parseLong(header_id), date);\n        SalesOrderHeaderTableAdapter.updateRemarks(dbOuter, Long.parseLong(header_id), Comment);\n        SalesOrderHeaderTableAdapter.updateLpo(dbOuter, Long.parseLong(header_id), lpoNumber);"
        );
        
        // 2. Middle inserts
        content = content.replace(
            "pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);",
            "pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(dbOuter, chmodel);"
        );
        content = content.replace(
            "RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeader(chmodel);",
            "RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeader(dbOuter, chmodel);"
        );
        content = content.replace(
            "NewCollectionHeaderTableAdapter.Remove(pkey);",
            "NewCollectionHeaderTableAdapter.Remove(dbOuter, pkey);"
        );
        content = content.replace(
            "PromotionDetailQualificationTableAdapter.insertAllQualificationItems(Qualmodel);",
            "PromotionDetailQualificationTableAdapter.insertAllQualificationItems(dbOuter, Qualmodel);"
        );
        content = content.replace(
            "PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(Assignmodel);",
            "PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(dbOuter, Assignmodel);"
        );
        content = content.replace(
            "PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(lineitemmodel);",
            "PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(dbOuter, lineitemmodel);"
        );
        content = content.replace(
            "FGValueTableAdapter.insertLineItemDisc(FGValuemodel);",
            "FGValueTableAdapter.insertLineItemDisc(dbOuter, FGValuemodel);"
        );
        content = content.replace(
            "NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);",
            "NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(dbOuter, model);"
        );
        content = content.replace(
            "RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetails(model, orderdeliveryheaderid);",
            "RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetails(dbOuter, model, orderdeliveryheaderid);"
        );
        content = content.replace(
            "CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount));",
            "CusOrderAmtTableAdapter.updateQuotationAmount(dbOuter, customer_id, Double.parseDouble(TotalOrderAmount));"
        );
        content = content.replace(
            "CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));",
            "CusOrderAmtTableAdapter.updateOrderAmount(dbOuter, customer_id, Double.parseDouble(TotalOrderAmount));"
        );
        content = content.replace(
            "SalesOrderHeaderTableAdapter.deletetrxnhdr();",
            "SalesOrderHeaderTableAdapter.deletetrxnhdr(dbOuter);"
        );
        content = content.replace(
            "SalesOrderDetailTableAdapter.deletetrxndetail();",
            "SalesOrderDetailTableAdapter.deletetrxndetail(dbOuter);"
        );
        content = content.replace(
            "AssignmentQtyTableAdapter.deletetempAssignmentData();",
            "AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);"
        );
        content = content.replace(
            "LineItemDiscTableAdapter.deletePromoRangeData();",
            "LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);"
        );
        content = content.replace(
            "QualificationQtyTableAdapter.deletetempAssignmentData();",
            "QualificationQtyTableAdapter.deletetempAssignmentData(dbOuter);"
        );
        content = content.replace(
            "NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));",
            "NewCollectionHeaderTableAdapter.deleteCollection(dbOuter, Integer.parseInt(pkey));"
        );

        // 3. Bottom of saveToDb
        content = content.replace(
            "                    .show();\n\n//            if(LoginSharedPref",
            "                    .show();\n\n            dbOuter.setTransactionSuccessful();\n        } catch (Exception e) {\n            e.printStackTrace();\n        } finally {\n            if (dbOuter.inTransaction()) {\n                dbOuter.endTransaction();\n            }\n        }\n\n//            if(LoginSharedPref"
        );
        
        Files.write(file.toPath(), content.getBytes(StandardCharsets.UTF_8));
        System.out.println("Modified OrderRequestConfirmationActivity.java");
    }
}
