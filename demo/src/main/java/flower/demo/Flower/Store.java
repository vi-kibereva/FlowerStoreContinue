package flower.demo.Flower;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;

/**
 * Represents a flower store that contains flowers, flower packs,
 * and flower buckets.
 * Provides methods to add items and search by various criteria.
 */
public final class Store {

    /** List of individual flowers in the store. */
    @Getter
    private final List<Flower> flowers = new ArrayList<>();

    /** List of flower packs in the store. */
    @Getter
    private final List<FlowerPack> flowerPacks = new ArrayList<>();

    /** List of flower buckets in the store. */
    @Getter
    private final List<FlowerBucket> flowerBuckets = new ArrayList<>();

    /**
     * Adds a flower to the store.
     *
     * @param flower the flower to add, must not be null
     */
    public void addFlower(final Flower flower) {
        if (flower != null) {
            flowers.add(flower);
        }
    }

    /**
     * Adds a flower pack to the store.
     *
     * @param pack the flower pack to add, must not be null
     */
    public void addFlowerPack(final FlowerPack pack) {
        if (pack != null) {
            flowerPacks.add(pack);
        }
    }

    /**
     * Adds a flower bucket to the store.
     *
     * @param bucket the flower bucket to add, must not be null
     */
    public void addFlowerBucket(final FlowerBucket bucket) {
        if (bucket != null) {
            flowerBuckets.add(bucket);
        }
    }

    /**
     * Search flowers by type, color, and optional price range.
     *
     * @param type the flower type to search for, or null to ignore
     * @param color the flower color to search for, or null to ignore
     * @param minPrice minimum price (negative to ignore)
     * @param maxPrice maximum price (negative to ignore)
     * @return list of matching flowers
     */
    public List<Flower> searchFlowers(final FlowerType type,
                                      final FlowerColor color,
                                      final double minPrice,
                                      final double maxPrice) {
        return flowers.stream()
                .filter(f -> type == null || f.getFlowerType() == type)
                .filter(f -> color == null
                        || f.getColor().equalsIgnoreCase(color.toString()))
                .filter(f -> (minPrice < 0
                        || f.getPrice() >= minPrice)
                        && (maxPrice < 0
                        || f.getPrice() <= maxPrice))
                .collect(Collectors.toList());
    }

    /**
     * Search flower packs by flower type and optional price range.
     *
     * @param type the flower type to search for, or null to ignore
     * @param minPrice minimum price (negative to ignore)
     * @param maxPrice maximum price (negative to ignore)
     * @return list of matching flower packs
     */
    public List<FlowerPack> searchFlowerPacks(final FlowerType type,
                                              final double minPrice,
                                              final double maxPrice) {
        return flowerPacks.stream()
                .filter(p -> type == null || (p.getFlower() != null
                        && p.getFlower().getFlowerType() == type))
                .filter(p -> (minPrice < 0
                        || p.getPrice() >= minPrice)
                        && (maxPrice < 0
                        || p.getPrice() <= maxPrice))
                .collect(Collectors.toList());
    }

    /**
     * Search buckets by total price.
     *
     * @param minPrice minimum total price (negative to ignore)
     * @param maxPrice maximum total price (negative to ignore)
     * @return list of matching flower buckets
     */
    public List<FlowerBucket> searchBucketsByPrice(final double minPrice,
                                                   final double maxPrice) {
        return flowerBuckets.stream()
                .filter(b -> (minPrice < 0 || b.getPrice() >= minPrice)
                        && (maxPrice < 0 || b.getPrice() <= maxPrice))
                .collect(Collectors.toList());
    }

    /**
     * Search for buckets that contain at least one pack of the given
     * flower type.
     *
     * @param type the flower type to search for, or null to return
     *             all buckets
     * @return list of matching flower buckets
     */
    public List<FlowerBucket> searchBucketsByFlowerType(
            final FlowerType type) {
        if (type == null) {
            return new ArrayList<>(flowerBuckets);
        }

        return flowerBuckets.stream()
                .filter(bucket -> bucketContainsType(bucket, type))
                .collect(Collectors.toList());
    }

    // --- Helper method ---
    private boolean bucketContainsType(final FlowerBucket bucket,
                                       final FlowerType type) {
        try {
            var packsField = FlowerBucket.class
                    .getDeclaredField("flowerPacks");
            packsField.setAccessible(true);
            List<FlowerPack> packs = (List<FlowerPack>)
                    packsField.get(bucket);
            if (packs == null) {
                return false;
            }

            return packs.stream()
                    .anyMatch(pack -> pack.getFlower() != null
                            && pack.getFlower().getFlowerType() == type);
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

}
