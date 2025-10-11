package flower.store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

/**
 * Unit tests for {@link FlowerPack}.
 */
public final class FlowerPackTest {

    /** Flower used in tests. */
    private Flower flower;

    /** FlowerPack used in tests. */
    private FlowerPack pack;

    /** Initializes the flower and pack before each test. */
    @BeforeEach
    public void init() {
        flower = new Flower(10.0, FlowerColor.RED, 5.0, FlowerType.ROSE);
        pack = new FlowerPack(flower, 3); // 3 * 5 = 15
    }

    /** Tests that getPrice returns the correct total price of the pack. */
    @Test
    public void testGetPrice() {
        Assertions.assertEquals(15.0, pack.getPrice());
    }

    /** Tests setters and getters for FlowerPack. */
    @Test
    public void testSettersAndGetters() {
        pack.setAmount(5);
        pack.setFlower(new Flower(12.0, FlowerColor.BLUE, 4.0, FlowerType.TULIP));

        Assertions.assertEquals(5, pack.getAmount());
        Assertions.assertEquals(FlowerType.TULIP, pack.getFlower().getFlowerType());
        Assertions.assertEquals("BLUE", pack.getFlower().getColor());
    }

    /** Tests that toString returns the expected string for both normal and empty packs. */
    @Test
    public void testToString() {
        final String expectedNormal = "3 RED ROSES with sepal of length 10.00 for the price of $15.00";
        Assertions.assertEquals(expectedNormal, pack.toString());

        FlowerPack emptyPack = new FlowerPack(null, 5);
        Assertions.assertEquals("Empty FlowerPack", emptyPack.toString());
    }
}
