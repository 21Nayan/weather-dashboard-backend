package com.portfolio.weather.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${openweather.api.base-url}")
    private String baseUrl;

    @Bean
    public WebClient openWeatherWebClient(WebClient.Builder builder) {
        return builder.baseUrl(baseUrl).build();
    }
}