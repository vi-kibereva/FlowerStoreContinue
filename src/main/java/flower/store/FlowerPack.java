package flower.store;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
public class FlowerPack {
  @Getter @Setter private Flower flower;
  @Getter @Setter private int amount;

  public double getPrice() {
    return flower.getPrice() * amount;
  }

  @Override
  public String toString() {
    if (flower == null) return "Empty FlowerPack";
    return String.format("%d %s %sS with sepal of length %.2f for the price of $%.2f", amount, flower.getColor(), flower.getFlowerType(), flower.getSepalLength(), getPrice());
  }
}
