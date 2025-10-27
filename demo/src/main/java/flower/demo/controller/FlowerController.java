package flower.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import flower.demo.Flower.*;

@RestController
public class FlowerController {
    @GetMapping("/flowers")
    public List<Flower> getFlowers(){
        return List.of(
            new Flower(FlowerColor.BLUE, 100, 10, FlowerType.TULIP)
        );
    }

}
