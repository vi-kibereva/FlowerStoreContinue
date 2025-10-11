package flower.store;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link Store}.
 */
public final class StoreTest {

    /** Store instance for testing. */
    private Store store;

    /** Rose flower used in tests. */
    private Flower rose;
    
    /** Tulip flower used in tests. */
    private Flower tulip;

    /** Rose pack used in tests. */
    private FlowerPack rosePack;
    
    /** Tulip pack used in tests. */
    private FlowerPack tulipPack;

    /** Flower bucket used in tests. */
    private FlowerBucket bucket;

    /** Initializes test data before each test. */
    @BeforeEach
    public void init() {
        store = new Store();

        final double roseSepal = 5.0;
        final double tulipSepal = 4.0;
        final double rosePrice = 10.0;
        final double tulipPrice = 8.0;
        final int roseAmount = 3;
        final int tulipAmount = 2;

        rose = new Flower(rosePrice, FlowerColor.RED, roseSepal, 
                FlowerType.ROSE);
        tulip = new Flower(tulipPrice, FlowerColor.BLUE, tulipSepal, 
                FlowerType.TULIP);

        rosePack = new FlowerPack(rose, roseAmount);
        tulipPack = new FlowerPack(tulip, tulipAmount);

        bucket = new FlowerBucket();
        bucket.addFlowerPack(rosePack);
        bucket.addFlowerPack(tulipPack);

        store.addFlower(rose);
        store.addFlower(tulip);
        store.addFlowerPack(rosePack);
        store.addFlowerPack(tulipPack);
        store.addFlowerBucket(bucket);
    }

    /** Tests searching flowers by type. */
    @Test
    public void testSearchFlowersByType() {
        List<Flower> result = store.searchFlowers(FlowerType.ROSE, 
                null, -1, -1);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(FlowerType.ROSE, 
                result.get(0).getFlowerType());
    }

    /** Tests searching flowers by color. */
    @Test
    public void testSearchFlowersByColor() {
        List<Flower> result = store.searchFlowers(null, 
                FlowerColor.BLUE, -1, -1);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("BLUE", result.get(0).getColor());
    }

    /** Tests searching flowers within a price range. */
    @Test
    public void testSearchFlowersByPriceRange() {
        final double minPrice = 4.5;
        final double maxPrice = 5.5;

        List<Flower> result = store.searchFlowers(null, null, 
                minPrice, maxPrice);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(FlowerType.ROSE, 
                result.get(0).getFlowerType());
    }

    /** Tests searching flower packs by type. */
    @Test
    public void testSearchFlowerPacksByType() {
        List<FlowerPack> result = store.searchFlowerPacks(
                FlowerType.TULIP, -1, -1);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(FlowerType.TULIP, 
                result.get(0).getFlower().getFlowerType());
    }

    /** Tests searching flower buckets by total price. */
    @Test
    public void testSearchBucketsByPrice() {
        final double minPrice = 20;
        final double maxPrice = 30;
        final double expectedPrice = 23.0;

        List<FlowerBucket> result = store.searchBucketsByPrice(
                minPrice, maxPrice);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(expectedPrice, result.get(0).getPrice());

        final String expectedStr = "FlowerBucket: 2 packs\n"
            + "  3 RED ROSES with sepal of length 10.00 for the price "
            + "of $15.00\n"
            + "  2 BLUE TULIPS with sepal of length 8.00 for the price "
            + "of $8.00\n"
            + "Total price: $23.00";
        Assertions.assertEquals(expectedStr, result.get(0).toString());
    }

    /** Tests searching buckets by flower type. */
    @Test
    public void testSearchBucketsByFlowerType() {
        List<FlowerBucket> result = store.searchBucketsByFlowerType(
                FlowerType.ROSE);
        Assertions.assertEquals(1, result.size());
    }
}