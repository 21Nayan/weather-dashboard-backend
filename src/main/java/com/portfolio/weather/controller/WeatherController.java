package com.portfolio.weather.controller;

import com.portfolio.weather.service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
@Validated
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/current")
    public ResponseEntity<Object> getCurrentWeather(@RequestParam String city, @RequestParam(defaultValue = "metric") String units) {
        return ResponseEntity.ok(weatherService.getCurrentWeather(city, units));
    }

    @GetMapping("/current-location")
    public ResponseEntity<Object> getCurrentLocationWeather(@RequestParam double lat, @RequestParam double lon, @RequestParam(defaultValue = "metric") String units) {
        return ResponseEntity.ok(weatherService.getCurrentWeatherByGeo(lat, lon, units));
    }

    @GetMapping("/forecast")
    public ResponseEntity<Object> getForecast(@RequestParam String city, @RequestParam(defaultValue = "metric") String units) {
        return ResponseEntity.ok(weatherService.getForecast(city, units));
    }

    @GetMapping("/air-quality")
    public ResponseEntity<Object> getAirQuality(@RequestParam double lat, @RequestParam double lon) {
        return ResponseEntity.ok(weatherService.getAirQuality(lat, lon));
    }

    @GetMapping("/search")
    public ResponseEntity<Object> searchCities(@RequestParam String query) {
        if (query == null || query.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Query cannot be empty");
        }
        return ResponseEntity.ok(weatherService.getCitySuggestions(query));
    }
}