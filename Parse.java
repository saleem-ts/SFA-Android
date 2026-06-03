import java.io.File;
import java.nio.file.Files;
public class Parse {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java").toPath()));
        
        // Remove all block comments and line comments safely
        String noComments = content.replaceAll("//.*", "").replaceAll("/\\*.*?\\*/", "");
        
        int start = noComments.indexOf("private void saveToDb");
        int tryStart = noComments.indexOf("try {", start);
        
        int braces = 0;
        int i = tryStart + 4; // index of '{'
        braces = 1;
        
        while(braces > 0 && i < noComments.length() - 1) {
            i++;
            if (noComments.charAt(i) == '{') braces++;
            if (noComments.charAt(i) == '}') braces--;
        }
        
        System.out.println("try block closes around: ");
        System.out.println(noComments.substring(Math.max(0, i-50), Math.min(noComments.length(), i+50)));
    }
}
