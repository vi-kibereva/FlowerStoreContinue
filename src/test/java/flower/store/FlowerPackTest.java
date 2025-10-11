package flower.store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FlowerPackTest {
    private Flower flower;
    private FlowerPack pack;

    @BeforeEach
    public void init() {
        flower = new Flower(10.0, FlowerColor.RED, 5.0, FlowerType.ROSE);
        pack = new FlowerPack(flower, 3);
    }

    @Test
    public void testGetPrice() {
        Assertions.assertEquals(15.0, pack.getPrice());
    }

    @Test
    public void testSettersAndGetters() {
        pack.setAmount(5);
        pack.setFlower(new Flower(12.0, FlowerColor.BLUE, 4.0, FlowerType.TULIP));

        Assertions.assertEquals(5, pack.getAmount());
        Assertions.assertEquals(FlowerType.TULIP, pack.getFlower().getFlowerType());
        Assertions.assertEquals("BLUE", pack.getFlower().getColor());
    }
@Test
public void testToString() {
    String expected = "3 RED ROSES with sepal of length 10.00 for the price of $15.00";
    Assertions.assertEquals(expected, pack.toString());

    FlowerPack emptyPack = new FlowerPack(null, 5);
    Assertions.assertEquals("Empty FlowerPack", emptyPack.toString());
}

}
