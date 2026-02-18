package uz.weather.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.weather.domain.City;
import uz.weather.domain.User;
import uz.weather.domain.WeatherForecast;
import uz.weather.service.CityService;
import uz.weather.service.UserService;
import uz.weather.service.WeatherService;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;
    private final CityService cityService;
    private final WeatherService weatherService;

    public UserController(UserService userService,
                          CityService cityService,
                          WeatherService weatherService) {
        this.userService = userService;
        this.cityService = cityService;
        this.weatherService = weatherService;
    }

    @GetMapping("/cities")
    public ResponseEntity<List<City>> getCities() {
        return ResponseEntity.ok(cityService.findAll());
    }

    @PostMapping("/subscribe/{cityId}")
    public ResponseEntity<String> subscribeToCity(@RequestParam Long userId,
                                                  @PathVariable Long cityId) {
        userService.subscribeToCity(userId, cityId);
        return ResponseEntity.ok("Subscribed successfully");
    }

    @GetMapping("/subscriptions/weather")
    public ResponseEntity<List<WeatherForecast>> getSubscriptionsWeather(
            @RequestParam Long userId,
            @RequestParam String period
    ) {
        User user = userService.getUser(userId);
        List<WeatherForecast> forecasts = weatherService.getForecastsForUserSubscriptions(user, period);
        return ResponseEntity.ok(forecasts);
    }

    @GetMapping("/subscriptions/cities")
    public ResponseEntity<?> getSubscribedCities(@RequestParam Long userId) {
        User user = userService.getUser(userId);
        return ResponseEntity.ok(user.getSubscriptions());
    }
}
