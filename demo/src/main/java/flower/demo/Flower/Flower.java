package flower.demo.Flower;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a flower with type, color, sepal length, and price.
 */
@Setter
@AllArgsConstructor
public final class Flower {


    /** Color of the flower. */
    private FlowerColor color;

    /** Price of the flower in dollars. */
    @Getter
    private double price;

    /** Length of the sepal in centimeters. */
    @Getter
    private double sepalLength;

    /** Type of the flower. */
    @Getter
    private FlowerType flowerType;

    /** Default constructor initializes an empty flower. */
    public Flower() {
        sepalLength = 0;
        color = FlowerColor.NONE;
        price = 0;
        flowerType = FlowerType.NONE;
    }

    /**
     * Copy constructor.
     *
     * @param flower the flower to copy
     */
    public Flower(final Flower flower) {
        this.sepalLength = flower.sepalLength;
        this.color = flower.color;
        this.price = flower.price;
        this.flowerType = flower.flowerType;
    }


    /**
     * Returns the color of the flower as a string.
     *
     * @return color name
     */
    public String getColor() {
        return color.toString();
    }

    /**
     * Returns the hexadecimal representation of the flower's color.
     *
     * @return hex color code
     */
    public String getHex() {
        return color.getHex();
    }

    /**
     * Returns a string representation of the flower.
     *
     * @return formatted flower description
     */
    @Override
    public String toString() {
        return String.format(
            "%s %s with sepal: %.2f that costs $%.2f",
            color, flowerType, sepalLength, price
        );
    }
}
