package flower.store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

/**
 * Unit tests for {@link FlowerPack}.
 */
public final class FlowerPackTest {

    /** Rose sepal length constant. */
    private static final double ROSE_SEPAL_LENGTH = 10.0;

    /** Rose price constant. */
    private static final double ROSE_PRICE = 5.0;

    /** Initial quantity constant. */
    private static final int INITIAL_QUANTITY = 3;

    /** Expected initial price constant. */
    private static final double EXPECTED_INITIAL_PRICE = 15.0;

    /** New quantity constant for testing updates. */
    private static final int NEW_QUANTITY = 5;

    /** Tulip sepal length constant. */
    private static final double TULIP_SEPAL_LENGTH = 12.0;

    /** Tulip price constant. */
    private static final double TULIP_PRICE = 4.0;

    /** Flower used in tests. */
    private Flower flower;

    /** FlowerPack used in tests. */
    private FlowerPack pack;

    /** Initializes the flower and pack before each test. */
    @BeforeEach
    public void init() {
        flower = new Flower(ROSE_SEPAL_LENGTH, FlowerColor.RED,
                ROSE_PRICE, FlowerType.ROSE);
        pack = new FlowerPack(flower, INITIAL_QUANTITY);
    }

    /** Tests that getPrice returns the correct total price of the pack. */
    @Test
    public void testGetPrice() {
        Assertions.assertEquals(EXPECTED_INITIAL_PRICE, pack.getPrice());
    }

    /** Tests setters and getters for FlowerPack. */
    @Test
    public void testSettersAndGetters() {
        pack.setAmount(NEW_QUANTITY);
        pack.setFlower(new Flower(TULIP_SEPAL_LENGTH, FlowerColor.BLUE,
                TULIP_PRICE, FlowerType.TULIP));

        Assertions.assertEquals(NEW_QUANTITY, pack.getAmount());
        Assertions.assertEquals(FlowerType.TULIP,
                pack.getFlower().getFlowerType());
        Assertions.assertEquals("BLUE", pack.getFlower().getColor());
    }

    /**
     * Tests that toString returns the expected string for both normal
     * and empty packs.
     */
    @Test
    public void testToString() {
        final String expectedNormal = "3 RED ROSES with sepal of length "
                + "10.00 for the price of $15.00";
        Assertions.assertEquals(expectedNormal, pack.toString());

        FlowerPack emptyPack = new FlowerPack(null, NEW_QUANTITY);
        Assertions.assertEquals("Empty FlowerPack", emptyPack.toString());
    }
}
