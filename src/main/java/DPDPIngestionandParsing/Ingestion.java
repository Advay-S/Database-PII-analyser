package DPDPIngestionandParsing;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class Ingestion {

public List<String> SQLLoader(Path path) throws IOException {
    String rawSql = Files.readString(path);
    rawSql = rawSql.replaceAll("/\\*[^*]*\\*+(?:[^/*][^*]*\\*+)*/", "");
    rawSql = rawSql.replaceAll("--[^\n]*", "");

    List<String> statements = smartSplit(rawSql);
    List<String> trimmedAndUseful = new ArrayList<>();

    for(String smt : statements){
        String trimmedString = smt.trim();
        if(trimmedString.toUpperCase().startsWith("CREATE TABLE")){
            trimmedAndUseful.add(trimmedString);
        }
    }


    for(String s : trimmedAndUseful){
        System.out.println(s);
    }
    return trimmedAndUseful;


}

    private List<String> smartSplit(String sql) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        boolean inSingleQuote = false;
        char prev = 0;

        for (char c : sql.toCharArray()) {

            if (c == '\'' && prev != '\\') {
                inSingleQuote = !inSingleQuote;
            }

            if (c == ';' && !inSingleQuote) {
                String stmt = current.toString().trim();
                if (!stmt.isEmpty()) {
                    result.add(stmt);
                }
                current = new StringBuilder();
            } else {
                current.append(c);
            }

            prev = c;
        }

        String last = current.toString().trim();
        if (!last.isEmpty()) {
            result.add(last);
        }

        return result;
    }
}

