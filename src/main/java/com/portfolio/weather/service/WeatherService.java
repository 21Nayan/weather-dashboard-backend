package com.portfolio.weather.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class WeatherService {

    private final WebClient webClient;

    @Value("${openweather.api.key}")
    private String apiKey;

    public WeatherService(WebClient openWeatherWebClient) {
        this.webClient = openWeatherWebClient;
    }

    @Cacheable(value = "currentWeather", key = "#city + '-' + #units")
    public Object getCurrentWeather(String city, String units) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/weather").queryParam("q", city).queryParam("units", units).queryParam("appid", apiKey).build())
                .retrieve().bodyToMono(Object.class).block();
    }
    
    @Cacheable(value = "currentWeatherGeo", key = "#lat + '-' + #lon + '-' + #units")
    public Object getCurrentWeatherByGeo(double lat, double lon, String units) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/weather").queryParam("lat", lat).queryParam("lon", lon).queryParam("units", units).queryParam("appid", apiKey).build())
                .retrieve().bodyToMono(Object.class).block();
    }

    @Cacheable(value = "forecast", key = "#city + '-' + #units")
    public Object getForecast(String city, String units) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/forecast").queryParam("q", city).queryParam("units", units).queryParam("appid", apiKey).build())
                .retrieve().bodyToMono(Object.class).block();
    }

    @Cacheable(value = "airQuality", key = "#lat + '-' + #lon")
    public Object getAirQuality(double lat, double lon) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/air_pollution").queryParam("lat", lat).queryParam("lon", lon).queryParam("appid", apiKey).build())
                .retrieve().bodyToMono(Object.class).block();
    }

    @Cacheable(value = "geocoding", key = "#query")
    public Object getCitySuggestions(String query) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.host("api.openweathermap.org").path("/geo/1.0/direct").queryParam("q", query).queryParam("limit", 5).queryParam("appid", apiKey).build())
                .retrieve().bodyToMono(Object.class).block();
    }
}