package com.example.weather.service;

import com.example.weather.dto.WeatherDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.json.JSONObject;

@Service
public class WeatherService {

    @Value("${openweather.api.key}")
    private String apiKey;

    public WeatherDTO getWeather(String city) {
        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";
        try {
            RestTemplate rest = new RestTemplate();
            String resp = rest.getForObject(url, String.class);
            JSONObject obj = new JSONObject(resp);

            WeatherDTO dto = new WeatherDTO();
            dto.setCity(obj.getString("name"));
            dto.setTemperature(Math.round(obj.getJSONObject("main").getDouble("temp")) + "°C");
            dto.setHumidity(obj.getJSONObject("main").getInt("humidity") + "%");
            dto.setDescription(obj.getJSONArray("weather").getJSONObject(0).getString("description"));
            return dto;
        } catch (Exception e) {
            return null; // controller will handle error message
        }
    }
}

