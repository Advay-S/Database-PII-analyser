package DPDPIngestionandParsing.Model;

public class ColumnDef {
    private String name;
    private String type ;
    private boolean isUnique;

    public ColumnDef(String name, String type, boolean isUnique) {
        this.name = name;
        this.type = type;
        this.isUnique = isUnique;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}
