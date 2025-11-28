package com.example.weather.controller;

import com.example.weather.dto.WeatherDTO;
import com.example.weather.service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService service;
    public WeatherController(WeatherService service) { this.service = service; }

    @GetMapping("/{city}")
    public ResponseEntity<?> getWeather(@PathVariable String city) {
        WeatherDTO dto = service.getWeather(city);
        if (dto == null) {
            return ResponseEntity.status(502).body("City Not Found or External API Error");
        }
        return ResponseEntity.ok(dto);
    }
}

