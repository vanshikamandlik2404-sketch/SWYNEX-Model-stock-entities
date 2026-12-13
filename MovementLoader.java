import java.io.IOException;
import java.nio.file.*;
import java.util.List;

/** Loads movements from CSV into a StockLedger. Bad rows are rejected, never silently fixed. */
public class MovementLoader {
    public static StockLedger loadCsv(Path path) throws IOException {
        StockLedger ledger = new StockLedger();
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {            // line 0 is the header
            String line = lines.get(i);
            if (line.isBlank()) continue;
            String[] p = line.split(",", -1);
            try {
                if (p.length != 5) throw new IllegalArgumentException("expected 5 fields, got " + p.length);
                Movement m = new Movement(p[0], new Item(p[1]), Direction.parse(p[2]),
                                          Integer.parseInt(p[3].trim()), p[4]);
                ledger.add(m);
            } catch (IllegalArgumentException e) {          // NumberFormatException is a subclass
                ledger.reject("line " + (i + 1) + ": " + e.getMessage());
            }
        }
        return ledger;
    }
}
