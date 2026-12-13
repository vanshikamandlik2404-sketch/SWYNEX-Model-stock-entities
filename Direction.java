/** Direction of a stock movement. */
public enum Direction {
    IN, OUT;

    public static Direction parse(String text) {
        if (text == null) throw new IllegalArgumentException("direction is missing");
        switch (text.trim().toLowerCase()) {
            case "in":  return IN;
            case "out": return OUT;
            default: throw new IllegalArgumentException("direction must be 'in' or 'out', got: " + text);
        }
    }
}
