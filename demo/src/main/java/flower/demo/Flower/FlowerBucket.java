package flower.demo.Flower;

import java.util.ArrayList;
import java.util.List;
import lombok.NoArgsConstructor;

/**
 * Represents a collection of flower packs as a bucket.
 */
@NoArgsConstructor
public final class FlowerBucket {

    /** List of flower packs in this bucket. */
    private List<FlowerPack> flowerPacks;

    /**
     * Adds a flower pack to the bucket.
     *
     * @param flowerPack the flower pack to add
     */
    public void addFlowerPack(final FlowerPack flowerPack) {
        if (flowerPacks == null) {
            flowerPacks = new ArrayList<>();
        }
        flowerPacks.add(flowerPack);
    }

    /**
     * Returns the total price of all flower packs in the bucket.
     *
     * @return total price
     */
    public double getPrice() {
        double price = 0;
        if (flowerPacks != null) {
            for (FlowerPack flowerPack : flowerPacks) {
                price += flowerPack.getPrice();
            }
        }
        return price;
    }

    /**
     * Returns a string representation of the bucket,
     * listing all flower packs and total price.
     *
     * @return formatted bucket description
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FlowerBucket: ")
          .append(flowerPacks != null ? flowerPacks.size() : 0)
          .append(" packs\n");

        if (flowerPacks != null) {
            for (FlowerPack pack : flowerPacks) {
                sb.append("  ").append(pack.toString()).append("\n");
            }
        }

        sb.append(String.format("Total price: $%.2f", getPrice()));
        return sb.toString();
    }
}
