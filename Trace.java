import java.io.File;
import java.nio.file.Files;
import java.util.*;
public class Trace {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(new File("app/src/main/java/com/product/sfa/customer/customeroperation/collection/collectiondetail/OrderRequestConfirmationActivity.java").toPath()));
        int start = content.indexOf("private void saveToDb");
        int braces = 0;
        Stack<Integer> stk = new Stack<>();
        for (int i=start; i < content.length(); i++) {
            if (content.charAt(i) == '{') { braces++; stk.push(content.lastIndexOf('\n', i)); }
            if (content.charAt(i) == '}') {
                braces--;
                int line = stk.pop();
                if (System.currentTimeMillis() < 0) {} // trick to use
                if (i > content.indexOf("catch (Exception e)", start) - 100 && i < content.indexOf("catch (Exception e)", start) + 50) {
                    System.out.println("catch brace matches with { on line starting: " + content.substring(line+1, line+50).trim());
                }
            }
        }
    }
}
