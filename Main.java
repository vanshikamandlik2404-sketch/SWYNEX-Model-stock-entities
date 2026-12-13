import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Main {
    static final List<String> results = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("output"));
        StringBuilder out = new StringBuilder();

        // ---------- T01: normal input ----------
        StockLedger normal = MovementLoader.loadCsv(Path.of("data/practice-data.csv"));
        out.append("=== Practice data: balances per SKU @ warehouse ===\n");
        normal.balances().forEach((k, v) -> out.append(String.format("%-16s %4d%n", k, v)));
        out.append("\nNegative balances (more OUT than IN recorded):\n");
        normal.negativeBalances().forEach((k, v) -> out.append(String.format("  %-16s %4d%n", k, v)));
        String t01 = "loaded=" + normal.size() + ", rejected=" + normal.getRejected().size();
        record("T01", "Normal input", "loaded=24, rejected=0", t01,
               "Loaded 24 rows from practice-data.csv; see output/run-output.txt");

        // ---------- T02: missing / empty input ----------
        StockLedger empty = MovementLoader.loadCsv(Path.of("data/tests/empty-input.csv"));
        String t02 = "loaded=" + empty.size() + ", rejected=" + empty.getRejected().size()
                   + ", balances=" + empty.balances().size();
        record("T02", "Missing or empty input", "loaded=0, rejected=0, balances=0", t02,
               "Header-only CSV: no crash, no invented values");

        // ---------- T03: constraint violations ----------
        StockLedger bad = MovementLoader.loadCsv(Path.of("data/tests/violations-input.csv"));
        String t03 = "loaded=" + bad.size() + ", rejected=" + bad.getRejected().size();
        record("T03", "Constraint violation", "loaded=1, rejected=4", t03,
               "Rejected: negative qty, bad direction, duplicate id, blank sku");
        out.append("\n=== Constraint-violation test: rejection reasons ===\n");
        bad.getRejected().forEach(r -> out.append("  ").append(r).append('\n'));

        // ---------- Extra: immutability demonstration ----------
        Movement m = new Movement("DEMO-1", new Item("SKU-X"), Direction.IN, 5, "WH-A");
        out.append("\nImmutability: Movement has only getters; id stays '")
           .append(m.getMovementId()).append("' (no setter exists, fields are final).\n");

        out.append("\n=== Validation summary ===\n");
        results.forEach(r -> out.append(r).append('\n'));
        System.out.print(out);
        Files.writeString(Path.of("output/run-output.txt"), out.toString());

        StringBuilder csv = new StringBuilder("test_id,test_case,expected,observed,pass_fail,evidence\n");
        results.forEach(r -> csv.append(r).append('\n'));
        Files.writeString(Path.of("output/validation-results.csv"), csv.toString());
    }

    static void record(String id, String name, String expected, String observed, String evidence) {
        String pf = expected.equals(observed) ? "PASS" : "FAIL";
        results.add(String.join(",", id, name, "\"" + expected + "\"", "\"" + observed + "\"", pf, "\"" + evidence + "\""));
    }
}
