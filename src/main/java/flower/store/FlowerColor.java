package flower.store;

public enum FlowerColor {
  /** Flower colors. */
  RED("#FF0000"),
  BLUE("#0000FF"),
  NONE("NONE");
  private final String stringRepresentation;

  FlowerColor(String stringRepresentation) {
    this.stringRepresentation = stringRepresentation;
  }

  @Override
  public String toString() {
    return this.name();
  }

  public String getHex() {
    return stringRepresentation;
  }
}
