import DPDPIngestionandParsing.Ingestion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestIngestion {



    @Test
    void testIngestionService() throws Exception {
      Ingestion ing = new Ingestion();
      ing.SQLLoader(Path.of("/Users/ashutosh/Downloads/archive (1)/schema.sql"));
    }
}
