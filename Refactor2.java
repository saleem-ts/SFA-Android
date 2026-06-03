import java.io.*;
import java.nio.file.*;
import java.util.regex.*;

public class Refactor2 {
    public static void main(String[] args) throws Exception {
        String[][] files = {
            {"app/src/main/java/com/product/sfa/utils/sqlite/adapter/NewCollectionHeaderTableAdapter.java", "deleteCollection"}
        };
        
        for (String[] f : files) {
            String path = f[0];
            String[] methods = f[1].split("\\|");
            File file = new File(path);
            if (!file.exists()) continue;
            
            String content = new String(Files.readAllBytes(file.toPath()));
            String newContent = content;
            
            for (String method : methods) {
                // simple search for public static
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
                        if (body.contains("SQLiteDatabase dbOuter")) continue;
                        
                        String prefix = m.group(1);
                        String argsList = m.group(2);
                        String newArgs = argsList.trim().isEmpty() ? "SQLiteDatabase dbOuter" : "SQLiteDatabase dbOuter, " + argsList;
                        
                        String overloaded = body.replace(method + "(" + argsList + ")", method + "(" + newArgs + ")");
                        
                        overloaded = overloaded.replaceAll("final\\s+SQLiteDatabase\\s+db\\s*=\\s*(?:open\\(\\)|DBHelper\\.getWritableDatabase\\(\\));?", "final SQLiteDatabase db = dbOuter;");
                        overloaded = overloaded.replaceAll("(?<!final\\s)SQLiteDatabase\\s+db\\s*=\\s*(?:open\\(\\)|openRead\\(\\)|DBHelper\\.getWritableDatabase\\(\\));?", "SQLiteDatabase db = dbOuter;");
                        
                        overloaded = overloaded.replaceAll("db\\.close\\(\\);?", "");
                        overloaded = overloaded.replaceAll("db\\.beginTransaction\\(\\);?", "");
                        overloaded = overloaded.replaceAll("db\\.setTransactionSuccessful\\(\\);?", "");
                        overloaded = overloaded.replaceAll("db\\.endTransaction\\(\\);?", "");
                        
                        newContent = newContent.replace(body, body + "\n\n" + overloaded);
                    }
                }
            }
            if (!newContent.equals(content)) {
                Files.write(file.toPath(), newContent.getBytes());
                System.out.println("Modified " + file.getName());
            }
        }
    }
}
