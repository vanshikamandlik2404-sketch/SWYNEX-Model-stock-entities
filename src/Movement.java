/** One stock movement. Immutable: all fields final, no setters, validated once at creation. */
public final class Movement {
    private final String movementId;
    private final Item item;
    private final Direction direction;
    private final int quantity;
    private final String warehouse;

    public Movement(String movementId, Item item, Direction direction, int quantity, String warehouse) {
        if (movementId == null || movementId.isBlank()) throw new IllegalArgumentException("movement_id is missing");
        if (item == null) throw new IllegalArgumentException("item is missing");
        if (direction == null) throw new IllegalArgumentException("direction is missing");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be > 0, got: " + quantity);
        if (warehouse == null || warehouse.isBlank()) throw new IllegalArgumentException("warehouse is missing");
        this.movementId = movementId.trim();
        this.item = item;
        this.direction = direction;
        this.quantity = quantity;
        this.warehouse = warehouse.trim();
    }

    public String getMovementId() { return movementId; }
    public Item getItem() { return item; }
    public Direction getDirection() { return direction; }
    public int getQuantity() { return quantity; }
    public String getWarehouse() { return warehouse; }

    /** +quantity for IN, -quantity for OUT. */
    public int signedQuantity() { return direction == Direction.IN ? quantity : -quantity; }

    @Override public String toString() {
        return movementId + " " + item.getSku() + " " + direction + " " + quantity + " " + warehouse;
    }
}
