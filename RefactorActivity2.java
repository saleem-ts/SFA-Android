import java.io.*;
import java.nio.file.*;

public class RefactorActivity2 {
    public static void main(String[] args) throws Exception {
        File file = new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java");
        String content = new String(Files.readAllBytes(file.toPath()));
        
        content = content.replace(
            "NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));",
            "NewCollectionHeaderTableAdapter.deleteCollection(dbOuter, Integer.parseInt(pkey));"
        );
        
        Files.write(file.toPath(), content.getBytes());
        System.out.println("Modified OrderRequestConfirmationActivity.java");
    }
}
