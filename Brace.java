import java.io.File;
import java.nio.file.Files;
public class Brace {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java").toPath()));
        int start = content.indexOf("private void saveToDb");
        int braces = 0;
        for (int i=start; i < content.length(); i++) {
            if (content.charAt(i) == '{') braces++;
            if (content.charAt(i) == '}') {
                braces--;
                if (braces < 0) {
                    System.out.println("Underflow at index " + i);
                    break;
                }
                if (braces == 0) {
                    System.out.println("Zero hit at " + i + ": " + content.substring(Math.max(0, i - 100), Math.min(content.length(), i + 100)));
                    break;
                }
            }
        }
    }
}
