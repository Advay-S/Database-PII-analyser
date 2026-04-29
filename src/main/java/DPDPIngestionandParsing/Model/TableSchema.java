package DPDPIngestionandParsing.Model;
import java.util.List;

public class TableSchema {
    private String TableName ;

    private List<ColumnDef> cols ;

    public TableSchema(String tableName, List<ColumnDef> cols) {
        TableName = tableName;
        this.cols = cols;
    }

    public String getTableName() {
        return TableName;
    }

    public List<ColumnDef> getCols() {
        return cols;
    }
}
