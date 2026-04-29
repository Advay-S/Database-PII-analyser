package DPDPIngestionandParsing;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.Statement;


public class ConvertToObjects {
    public void convertIntoObjects(String abc) throws JSQLParserException {

Statement statement =  CCJSqlParserUtil.parse(abc);


    }
}
