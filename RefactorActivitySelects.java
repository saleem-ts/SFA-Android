import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class RefactorActivitySelects {
    public static void main(String[] args) throws Exception {
        File file = new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java");
        String content = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        
        // Let's do string replacements exactly
        
        String[] replaces = {
            {"SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id)", "SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderDataDb(dbOuter, header_id)"},
            {"CustomerTableAdapter.getSingleCustomerType(customer_id)", "CustomerTableAdapter.getSingleCustomerTypeDb(dbOuter, customer_id)"},
            {"NewCollectionHeaderTableAdapter.getCollectionNumber(Integer.parseInt(pkey))", "NewCollectionHeaderTableAdapter.getCollectionNumberDb(dbOuter, Integer.parseInt(pkey))"},
            {"NewCollectionHeaderTableAdapter.getCollectionQuotationamt(Integer.parseInt(pkey))", "NewCollectionHeaderTableAdapter.getCollectionQuotationamtDb(dbOuter, Integer.parseInt(pkey))"},
            {"NewCollectionHeaderTableAdapter.Dataexist(Integer.parseInt(pkey))", "NewCollectionHeaderTableAdapter.DataexistDb(dbOuter, Integer.parseInt(pkey))"},
            {"SalesOrderHeaderTableAdapter.GetSalesHeaderID(header_id)", "SalesOrderHeaderTableAdapter.GetSalesHeaderIDDb(dbOuter, header_id)"},
            {"SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id))", "SalesOrderDetailTableAdapter.getSalesOrderDetailsDb(dbOuter, String.valueOf(header_id))"},
            {"RouteItemsSelUOMTableAdapter.getUomPrice(", "RouteItemsSelUOMTableAdapter.getUomPriceDb(dbOuter, "},
            {"RouteItemsSelUOMTableAdapter.getSellingPriceNew(", "RouteItemsSelUOMTableAdapter.getSellingPriceNewDb(dbOuter, "},
            {"QualificationQtyTableAdapter.getAllQualDetails()", "QualificationQtyTableAdapter.getAllQualDetailsDb(dbOuter)"},
            {"AssignmentQtyTableAdapter.getAllAssignDetails()", "AssignmentQtyTableAdapter.getAllAssignDetailsDb(dbOuter)"},
            {"LineItemDiscTableAdapter.getAllAssignDetails()", "LineItemDiscTableAdapter.getAllAssignDetailsDb(dbOuter)"},
            {"FGValueTempTableAdapter.getAllAssignDetails()", "FGValueTempTableAdapter.getAllAssignDetailsDb(dbOuter)"}
        };
        
        for (String[] rep : replaces) {
            content = content.replace(rep[0], rep[1]);
        }
        
        Files.write(file.toPath(), content.getBytes(StandardCharsets.UTF_8));
        System.out.println("Replaced select methods in Activity");
    }
}
