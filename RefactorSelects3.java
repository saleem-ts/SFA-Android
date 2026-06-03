import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.regex.*;

public class RefactorSelects3 {
    public static void main(String[] args) throws Exception {
        String[][] files = {
            {"app/src/main/java/com/product/sfa/utils/sqlite/adapter/ARCollectionHeaderTableAdapter.java", "getCountWithConditionForLast"},
            {"app/src/main/java/com/product/sfa/utils/sqlite/adapter/NewCollectionHeaderTableAdapter.java", "updatevoidflag|getCollectionTotalAmount|IsOnline"},
            {"app/src/main/java/com/product/sfa/utils/sqlite/adapter/master/RecentOrderDeliveryHeaderTableAdapter.java", "updateStatus"}
        };
        
        for (String[] f : files) {
            String path = f[0];
            String[] methods = f[1].split("\\|");
            File file = new File(path);
            if (!file.exists()) { System.out.println("not found " + path); continue; }
            
            String content = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
            String newContent = content;
            boolean modified = false;
            
            for (String method : methods) {
                Pattern p = Pattern.compile("(public\\s+static\\s+(?:[\\w<>\\[\\]]+\\s+)+)" + method + "\\s*\\((.*?)\\)\\s*\\{");
                Matcher m = p.matcher(content);
                while (m.find()) {
                    int start = m.start();
                    int openBraces = 0;
                    int end = -1;
                    for (int i = m.end() - 1; i < content.length(); i++) {
                        char c = content.charAt(i);
                        if (c == '{') openBraces++;
                        else if (c == '}') {
                            openBraces--;
                            if (openBraces == 0) {
                                end = i + 1;
                                break;
                            }
                        }
                    }
                    if (end != -1) {
                        String body = content.substring(start, end);
                        if (newContent.contains(method + "Db(")) continue;
                        String argsList = m.group(2);
                        String newArgs = argsList.trim().isEmpty() ? "SQLiteDatabase dbOuter" : "SQLiteDatabase dbOuter, " + argsList;
                        String overloaded = body.replace(method + "(" + argsList + ")", method + "Db(" + newArgs + ")");
                        
                        overloaded = overloaded.replaceAll("(?<!final\\s)SQLiteDatabase\\s+db\\s*=\\s*(?:open\\(\\)|openRead\\(\\)|DBHelper\\.getWritableDatabase\\(\\));?", "SQLiteDatabase db = dbOuter;");
                        overloaded = overloaded.replaceAll("final\\s+SQLiteDatabase\\s+db\\s*=\\s*(?:open\\(\\)|openRead\\(\\)|DBHelper\\.getWritableDatabase\\(\\));?", "final SQLiteDatabase db = dbOuter;");
                        
                        overloaded = overloaded.replaceAll("db\\.close\\(\\);?", "");
                        
                        // Handle beginTransaction / endTransaction / setTransactionSuccessful as we are relying on dbOuter.
                        overloaded = overloaded.replaceAll("db\\.beginTransaction\\(\\);?", "");
                        overloaded = overloaded.replaceAll("db\\.setTransactionSuccessful\\(\\);?", "");
                        overloaded = overloaded.replaceAll("(?s)finally\\s*\\{[^}]*?(?:db\\.endTransaction\\(\\);?)[^}]*?\\}", ""); // remove finally containing db.endTransaction
                        overloaded = overloaded.replaceAll("catch\\s*\\([^)]+\\)\\s*\\{([^}]*)\\}(?!\\s*finally)", "catch (Exception e) {  }"); // Keep catch but do nothing special if finally is gone
                        // Actually, wait, replacing finally block logic specifically is easier.
                        // Let's just remove db.beginTransaction, db.setTransactionSuccessful, and db.endTransaction individually. That'll leave a try/catch/finally block which is valid Java syntax even if the finally is empty or only has formatting!
                        overloaded = overloaded.replaceAll("db\\.endTransaction\\(\\);?", "");
                        
                        if (!body.equals(overloaded)) {
                            newContent = newContent.replace(body, body + "\n\n" + overloaded);
                            modified = true;
                        }
                    }
                }
            }
            if (modified) {
                Files.write(file.toPath(), newContent.getBytes(StandardCharsets.UTF_8));
                System.out.println("Modified " + file.getName());
            }
        }
    }
}
