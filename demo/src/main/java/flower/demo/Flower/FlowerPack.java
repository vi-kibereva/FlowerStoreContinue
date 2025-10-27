package flower.demo.Flower;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a pack of flowers, containing a specific flower type and amount.
 */
@AllArgsConstructor
public class FlowerPack {
    /** The flower in the pack. */
    @Getter @Setter
    private Flower flower;

    /** Number of flowers in the pack. */
    @Getter @Setter
    private int amount;

    /**
     * Calculates the total price of the flower pack.
     *
     * @return total price
     */
    public double getPrice() {
        return flower.getPrice() * amount;
    }

    /**
     * Returns a string representation of the flower pack.
     *
     * @return string describing the flower pack
     */
    @Override
    public String toString() {
        if (flower == null) {
            return "Empty FlowerPack";
        }
        return String.format(
            "%d %s %sS with sepal of length %.2f for the price of $%.2f",
            amount,
            flower.getColor(),
            flower.getFlowerType(),
            flower.getSepalLength(),
            getPrice()
        );
    }
}
