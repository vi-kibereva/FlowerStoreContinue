package flower.store;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@AllArgsConstructor
public class Flower {
  @Getter private double sepalLength;
  private FlowerColor color;
  @Getter private double price;
  @Getter private FlowerType flowerType;

  public Flower() {
    sepalLength = 0;
    color = FlowerColor.NONE;
    price = 0;
    flowerType = FlowerType.NONE;
  }

  public Flower(Flower flower) {
    this.sepalLength = flower.sepalLength;
    this.color = flower.color;
    this.price = flower.price;
    this.flowerType = flower.flowerType;
  }

  public String getColor() {
    return color.toString();
  }
  public String getHex(){
    return color.getHex();
  }

  @Override
  public String toString() {
    return String.format(
        "%s %s with sepal: %.2f that costs $%.2f", color, flowerType, sepalLength, price);
  }
}
