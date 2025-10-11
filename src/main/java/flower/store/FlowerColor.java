package flower.store;

/**
 * Enum representing flower colors, each with a corresponding HEX code.
 */
public enum FlowerColor {
    /** Red color. */
    RED("#FF0000"),
    /** Blue color. */
    BLUE("#0000FF"),
    /** No color. */
    NONE("NONE");

    /** HEX or string representation of the color. */
    private final String hex;

    /**
     * Constructor for FlowerColor enum.
     *
     * @param hex the HEX code or string representation of the color
     */
    FlowerColor(final String hex) {
        this.hex = hex;
    }

    /**
     * Returns the name of the color.
     *
     * @return color name
     */
    @Override
    public String toString() {
        return this.name();
    }

    /**
     * Returns the HEX code or string representation of the color.
     *
     * @return HEX code or string
     */
    public String getHex() {
        return hex;
    }
}
