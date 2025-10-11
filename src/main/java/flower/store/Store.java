package flower.store;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;

public class Store {

  @Getter private List<Flower> flowers = new ArrayList<>();
  @Getter private List<FlowerPack> flowerPacks = new ArrayList<>();
  @Getter private List<FlowerBucket> flowerBuckets = new ArrayList<>();

  // --- Add methods ---
  public void addFlower(Flower flower) {
    if (flower != null) flowers.add(flower);
  }

  public void addFlowerPack(FlowerPack pack) {
    if (pack != null) flowerPacks.add(pack);
  }

  public void addFlowerBucket(FlowerBucket bucket) {
    if (bucket != null) flowerBuckets.add(bucket);
  }

  // --- Search methods ---

  /** Search flowers by type, color, and optional price range. */
  public List<Flower> searchFlowers(
      FlowerType type, FlowerColor color, double minPrice, double maxPrice) {
    return flowers.stream()
        .filter(f -> type == null || f.getFlowerType() == type)
        .filter(f -> color == null || f.getColor().equalsIgnoreCase(color.toString()))
        .filter(
            f ->
                (minPrice < 0 || f.getPrice() >= minPrice)
                    && (maxPrice < 0 || f.getPrice() <= maxPrice))
        .collect(Collectors.toList());
  }

  /** Search flower packs by flower type and optional price range. */
  public List<FlowerPack> searchFlowerPacks(FlowerType type, double minPrice, double maxPrice) {
    return flowerPacks.stream()
        .filter(
            p -> type == null || (p.getFlower() != null && p.getFlower().getFlowerType() == type))
        .filter(
            p ->
                (minPrice < 0 || p.getPrice() >= minPrice)
                    && (maxPrice < 0 || p.getPrice() <= maxPrice))
        .collect(Collectors.toList());
  }

  /** Search buckets by total price. */
  public List<FlowerBucket> searchBucketsByPrice(double minPrice, double maxPrice) {
    return flowerBuckets.stream()
        .filter(
            b ->
                (minPrice < 0 || b.getPrice() >= minPrice)
                    && (maxPrice < 0 || b.getPrice() <= maxPrice))
        .collect(Collectors.toList());
  }

  /** Search for buckets that contain at least one pack of the given flower type. */
  public List<FlowerBucket> searchBucketsByFlowerType(FlowerType type) {
    if (type == null) {
      return new ArrayList<>(flowerBuckets);
    }

    return flowerBuckets.stream()
        .filter(bucket -> bucketContainsType(bucket, type))
        .collect(Collectors.toList());
  }

  // --- Helper method ---
  private boolean bucketContainsType(FlowerBucket bucket, FlowerType type) {
    try {
      var packsField = FlowerBucket.class.getDeclaredField("flowerPacks");
      packsField.setAccessible(true);
      List<FlowerPack> packs = (List<FlowerPack>) packsField.get(bucket);
      if (packs == null) return false;

      return packs.stream()
          .anyMatch(pack -> pack.getFlower() != null && pack.getFlower().getFlowerType() == type);
    } catch (ReflectiveOperationException e) {
      return false;
    }
  }

}
