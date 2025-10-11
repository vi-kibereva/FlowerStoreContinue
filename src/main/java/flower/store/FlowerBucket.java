package flower.store;

import java.util.ArrayList;
import java.util.List;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class FlowerBucket {
  private List<FlowerPack> flowerPacks;

  public void addFlowerPack(FlowerPack flowerPack) {
    if (flowerPacks == null) {
      flowerPacks = new ArrayList<>();
    }
    flowerPacks.add(flowerPack);
  }

  public double getPrice() {
    double price = 0;
    for (FlowerPack flowerPack : flowerPacks) {
      price += flowerPack.getPrice();
    }
    return price;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("FlowerBucket: ").append(flowerPacks.size()).append(" packs\n");
    for (FlowerPack pack : flowerPacks) {
      sb.append("  ").append(pack.toString()).append("\n");
    }
    sb.append(String.format("Total price: $%.2f", getPrice()));
    return sb.toString();
  }
}
