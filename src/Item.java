/** A stock item. Immutable: the SKU is final and set once in the constructor. */
public final class Item {
    private final String sku;

    public Item(String sku) {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("sku is missing");
        this.sku = sku.trim();
    }

    public String getSku() { return sku; }

    @Override public boolean equals(Object o) { return o instanceof Item i && i.sku.equals(sku); }
    @Override public int hashCode() { return sku.hashCode(); }
    @Override public String toString() { return "Item(" + sku + ")"; }
}
