package smart_home.temperature.controllers;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/temperature")
public class TemperatureController {

    private final Random random = new Random();

    @GetMapping
    public Temperature getTemperatureByLocaltion(@RequestParam(required = false) String location) {
        System.out.println("Received temperature request for location: " + location);
        double temperature = 15.0 + (random.nextDouble() * 15.0);
        return new Temperature(Math.round(temperature * 10.0) / 10.0);
    }

    @GetMapping("/{id}")
    public Temperature getTemperatureBySensorId(@PathVariable int id) {
        System.out.println("Received temperature request for sensor: " + id);
        double temperature = 15.0 + (random.nextDouble() * 15.0);
        return new Temperature(Math.round(temperature * 10.0) / 10.0);
    }

    public record Temperature(double value) {}

}
