package flower.store;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link FlowerBucket}.
 */
public final class FlowerBucketTest {

    private FlowerBucket bucket;
    private FlowerPack rosePack;
    private FlowerPack tulipPack;

    /** Initializes the test bucket with two packs before each test. */
    @BeforeEach
    public void init() {
        bucket = new FlowerBucket();

        Flower rose = new Flower(10.0, FlowerColor.RED, 5.0, FlowerType.ROSE);
        Flower tulip = new Flower(8.0, FlowerColor.BLUE, 4.0, FlowerType.TULIP);

        rosePack = new FlowerPack(rose, 3); // 3 * 5 = 15
        tulipPack = new FlowerPack(tulip, 2); // 2 * 4 = 8

        bucket.addFlowerPack(rosePack);
        bucket.addFlowerPack(tulipPack);
    }

    /** Tests that the total price of the bucket is correct. */
    @Test
    public void testTotalPrice() {
        Assertions.assertEquals(23.0, bucket.getPrice());
    }

    /** Tests adding a new flower pack updates the bucket price correctly. */
    @Test
    public void testAddFlowerPack() {
        FlowerPack newPack = new FlowerPack(
            new Flower(5.0, FlowerColor.RED, 2.0, FlowerType.CHAMOMILE),
            10
        );
        bucket.addFlowerPack(newPack);

        Assertions.assertEquals(43.0, bucket.getPrice());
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
