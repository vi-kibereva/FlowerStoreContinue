package flower.store;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StoreTest {

  private Store store;
  private Flower rose;
  private Flower tulip;
  private FlowerPack rosePack;
  private FlowerPack tulipPack;
  private FlowerBucket bucket;

  @BeforeEach
  public void init() {
    store = new Store();

    rose = new Flower(10.0, FlowerColor.RED, 5.0, FlowerType.ROSE);
    tulip = new Flower(8.0, FlowerColor.BLUE, 4.0, FlowerType.TULIP);

    rosePack = new FlowerPack(rose, 3); // price = 15
    tulipPack = new FlowerPack(tulip, 2); // price = 8

    bucket = new FlowerBucket();
    bucket.addFlowerPack(rosePack);
    bucket.addFlowerPack(tulipPack);

    store.addFlower(rose);
    store.addFlower(tulip);
    store.addFlowerPack(rosePack);
    store.addFlowerPack(tulipPack);
    store.addFlowerBucket(bucket);
  }

  @Test
  public void testSearchFlowersByType() {
    List<Flower> result = store.searchFlowers(FlowerType.ROSE, null, -1, -1);
    Assertions.assertEquals(1, result.size());
    Assertions.assertEquals(FlowerType.ROSE, result.get(0).getFlowerType());
  }

  @Test
  public void testSearchFlowersByColor() {
    List<Flower> result = store.searchFlowers(null, FlowerColor.BLUE, -1, -1);
    Assertions.assertEquals(1, result.size());
    Assertions.assertEquals("BLUE", result.get(0).getColor());
  }

  @Test
  public void testSearchFlowersByPriceRange() {
    List<Flower> result = store.searchFlowers(null, null, 4.5, 5.5);
    Assertions.assertEquals(1, result.size());
    Assertions.assertEquals(FlowerType.ROSE, result.get(0).getFlowerType());
  }

  @Test
  public void testSearchFlowerPacksByType() {
    List<FlowerPack> result = store.searchFlowerPacks(FlowerType.TULIP, -1, -1);
    Assertions.assertEquals(1, result.size());
    Assertions.assertEquals(FlowerType.TULIP, result.get(0).getFlower().getFlowerType());
  }

  @Test
  public void testSearchBucketsByPrice() {
    List<FlowerBucket> result = store.searchBucketsByPrice(20, 30);
    Assertions.assertEquals(1, result.size());
    Assertions.assertEquals(23.0, result.get(0).getPrice());
    Assertions.assertEquals("FlowerBucket: 2 packs\n" +
                  "  3 RED ROSES with sepal of length 10.00 for the price of $15.00\n" +
                  "  2 BLUE TULIPS with sepal of length 8.00 for the price of $8.00\n" +
                  "Total price: $23.00", result.get(0).toString());
  }

  @Test
  public void testSearchBucketsByFlowerType() {
    List<FlowerBucket> result = store.searchBucketsByFlowerType(FlowerType.ROSE);
    Assertions.assertEquals(1, result.size());
  }

}
