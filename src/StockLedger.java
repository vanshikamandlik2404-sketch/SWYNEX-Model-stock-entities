import java.util.*;

/** Collects accepted movements, rejects bad ones, and computes balances per SKU + warehouse. */
public class StockLedger {
    private final Map<String, Movement> movements = new LinkedHashMap<>();   // keyed by movement_id
    private final List<String> rejected = new ArrayList<>();

    /** Adds a movement; returns false (and records the reason) if the id is a duplicate. */
    public boolean add(Movement m) {
        if (movements.containsKey(m.getMovementId())) {
            rejected.add(m.getMovementId() + ": duplicate movement_id");
            return false;
        }
        movements.put(m.getMovementId(), m);
        return true;
    }

    public void reject(String reason) { rejected.add(reason); }

    public int size() { return movements.size(); }
    public List<String> getRejected() { return Collections.unmodifiableList(rejected); }

    /** Balance per "SKU @ warehouse", sorted by key. */
    public Map<String, Integer> balances() {
        Map<String, Integer> result = new TreeMap<>();
        for (Movement m : movements.values()) {
            String key = m.getItem().getSku() + " @ " + m.getWarehouse();
            result.merge(key, m.signedQuantity(), Integer::sum);
        }
        return result;
    }

    /** Balances that are below zero (outgoing more than recorded incoming). */
    public Map<String, Integer> negativeBalances() {
        Map<String, Integer> neg = new TreeMap<>();
        balances().forEach((k, v) -> { if (v < 0) neg.put(k, v); });
        return neg;
    }
}
