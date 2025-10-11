package flower.store;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link FlowerBucket}.
 */
public final class FlowerBucketTest {

    /** Rose sepal length constant. */
    private static final double ROSE_SEPAL_LENGTH = 10.0;

    /** Rose price constant. */
    private static final double ROSE_PRICE = 5.0;

    /** Tulip sepal length constant. */
    private static final double TULIP_SEPAL_LENGTH = 8.0;

    /** Tulip price constant. */
    private static final double TULIP_PRICE = 4.0;

    /** Rose quantity constant. */
    private static final int ROSE_QUANTITY = 3;

    /** Tulip quantity constant. */
    private static final int TULIP_QUANTITY = 2;

    /** Expected initial price constant. */
    private static final double EXPECTED_INITIAL_PRICE = 23.0;

    /** Chamomile sepal length constant. */
    private static final double CHAMOMILE_SEPAL_LENGTH = 5.0;

    /** Chamomile price constant. */
    private static final double CHAMOMILE_PRICE = 2.0;

    /** Chamomile quantity constant. */
    private static final int CHAMOMILE_QUANTITY = 10;

    /** Expected price after adding chamomile pack. */
    private static final double EXPECTED_PRICE_AFTER_ADD = 43.0;

    /** The flower bucket instance used for testing. */
    private FlowerBucket bucket;

    /** A pack of roses used in the test bucket. */
    private FlowerPack rosePack;

    /** A pack of tulips used in the test bucket. */
    private FlowerPack tulipPack;

    /** Initializes the test bucket with two packs before each test. */
    @BeforeEach
    public void init() {
        bucket = new FlowerBucket();

        Flower rose = new Flower(ROSE_SEPAL_LENGTH, FlowerColor.RED,
                ROSE_PRICE, FlowerType.ROSE);
        Flower tulip = new Flower(TULIP_SEPAL_LENGTH, FlowerColor.BLUE,
                TULIP_PRICE, FlowerType.TULIP);

        rosePack = new FlowerPack(rose, ROSE_QUANTITY);
        tulipPack = new FlowerPack(tulip, TULIP_QUANTITY);

        bucket.addFlowerPack(rosePack);
        bucket.addFlowerPack(tulipPack);
    }

    /** Tests that the total price of the bucket is correct. */
    @Test
    public void testTotalPrice() {
        Assertions.assertEquals(EXPECTED_INITIAL_PRICE, bucket.getPrice());
    }

    /** Tests adding a new flower pack updates the bucket price correctly. */
    @Test
    public void testAddFlowerPack() {
        FlowerPack newPack = new FlowerPack(
            new Flower(CHAMOMILE_SEPAL_LENGTH, FlowerColor.RED,
                    CHAMOMILE_PRICE, FlowerType.CHAMOMILE),
            CHAMOMILE_QUANTITY
        );
        bucket.addFlowerPack(newPack);

        Assertions.assertEquals(EXPECTED_PRICE_AFTER_ADD,
                bucket.getPrice());
    }

    /** Tests that {@link FlowerBucket#toString()} contains expected info. */
    @Test
    public void testToString() {
        String bucketStr = bucket.toString();

        Assertions.assertTrue(bucketStr.contains("FlowerBucket: 2 packs"));
        Assertions.assertTrue(bucketStr.contains(
            "3 RED ROSES with sepal of length 10.00 for the price of $15.00"
        ));
        Assertions.assertTrue(bucketStr.contains(
            "2 BLUE TULIPS with sepal of length 8.00 for the price of $8.00"
        ));
        Assertions.assertTrue(bucketStr.contains("Total price: $23.00"));
    }
}
