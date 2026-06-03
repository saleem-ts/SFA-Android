import java.io.File;
import java.nio.file.Files;

public class Checker {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java").toPath()));
        int start = content.indexOf("private void saveToDb");
        int end = content.length();
        int braces = 0;
        for (int i = start; i < end; i++) {
            if (content.charAt(i) == '{') braces++;
            if (content.charAt(i) == '}') {
                braces--;
                if (braces == 0) {
                    System.out.println("End of saveToDb found at index " + i + ", line starts around here:");
                    int lineStart = content.lastIndexOf('\n', i);
                    int lineEnd = content.indexOf('\n', i);
                    if (lineStart == -1) lineStart = 0;
                    if (lineEnd == -1) lineEnd = content.length();
                    System.out.println(content.substring(lineStart, lineEnd));
                    break;
                }
            }
        }
    }
}
