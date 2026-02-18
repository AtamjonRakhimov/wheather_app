package uz.weather.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.weather.domain.City;
import uz.weather.domain.User;
import uz.weather.domain.WeatherForecast;
import uz.weather.dto.CityRequest;
import uz.weather.dto.UserUpdateRequest;
import uz.weather.dto.WeatherForecastRequest;
import uz.weather.service.CityService;
import uz.weather.service.UserService;
import uz.weather.service.WeatherService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;
    private final CityService cityService;
    private final WeatherService weatherService;

    public AdminController(UserService userService,
                           CityService cityService,
                           WeatherService weatherService) {
        this.userService = userService;
        this.cityService = cityService;
        this.weatherService = weatherService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.findAllUsers());
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestBody UserUpdateRequest request) {
        User user = userService.getUser(id);
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        if (request.getRole() != null) {
            user.setRole(request.getRole());
        }
        return ResponseEntity.ok(userService.save(user));
    }

    @GetMapping("/cities")
    public ResponseEntity<List<City>> getAllCities() {
        return ResponseEntity.ok(cityService.findAll());
    }

    @PostMapping("/cities")
    public ResponseEntity<City> addCity(@RequestBody CityRequest request) {
        return ResponseEntity.ok(cityService.create(request));
    }

    @PutMapping("/cities/{id}")
    public ResponseEntity<City> editCity(@PathVariable Long id,
                                         @RequestBody CityRequest request) {
        return ResponseEntity.ok(cityService.update(id, request));
    }

    @PostMapping("/forecasts")
    public ResponseEntity<WeatherForecast> addForecast(@RequestBody WeatherForecastRequest request) {
        return ResponseEntity.ok(weatherService.createForecast(request));
    }
}