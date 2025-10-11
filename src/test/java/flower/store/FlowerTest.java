package flower.store;

import java.util.Random;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link Flower}.
 */
public final class FlowerTest {

    /** Random generator for testing prices. */
    private static final Random RANDOM_GENERATOR = new Random();

    /** Maximum price used in random tests. */
    private static final int MAX_PRICE = 100;

    /** Flower instance used in tests. */
    private Flower flower;

    /** Initializes a new flower before each test. */
    @BeforeEach
    public void init() {
        flower = new Flower();
    }

    /** Tests setting and getting the price of a flower. */
    @Test
    public void testPrice() {
        int price = RANDOM_GENERATOR.nextInt(MAX_PRICE);
        flower.setPrice(price);
        Assertions.assertEquals(price, flower.getPrice());
    }

    /** Tests setting and getting the color of a flower. */
    @Test
    public void testColor() {
        FlowerColor color = FlowerColor.RED;
        flower.setColor(color);
        Assertions.assertEquals("RED", flower.getColor()); // Assuming getColor now returns name
    }

    /** Tests the string representation of a flower. */
    @Test
    public void testToString() {
        final double testPrice = 10.0;
        final double testSepal = 5.5;

        flower.setFlowerType(FlowerType.ROSE);
        flower.setColor(FlowerColor.RED);
        flower.setPrice(testPrice);
        flower.setSepalLength(testSepal);

        final String expected = String.format("RED ROSE with sepal: %.2f that costs $%.2f", testSepal, testPrice);
        Assertions.assertEquals(expected, flower.toString());
    }
}
