package com.weatherapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.weatherapp.model.WeatherData;
import java.util.*;

@Controller
public class WeatherController {
    private List<String> favorites = new ArrayList<>();
    private Map<String, WeatherData> cityWeather = new HashMap<>();
    private Random random = new Random();

    private static final String[] CONDITIONS = {
        "Sunny", "Cloudy", "Partly Cloudy", "Rainy", 
        "Thunderstorm", "Snowy", "Windy", "Clear", 
        "Foggy", "Overcast"
    };

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("favorites", favorites);
        return "index";
    }

    @PostMapping("/search")
    public String searchWeather(@RequestParam String location, Model model) {
        if (location == null || location.trim().isEmpty()) {
            return "redirect:/";
        }

        String normalizedLocation = location.trim();
        String key = normalizedLocation.toLowerCase();
        
        if (!cityWeather.containsKey(key)) {
            WeatherData weatherData = new WeatherData();
            weatherData.setLocation(normalizedLocation);
            weatherData.setTemperature(Math.round((random.nextDouble() * 50 - 10) * 10.0) / 10.0);
            weatherData.setHumidity(30 + random.nextInt(71));
            weatherData.setWindSpeed(random.nextInt(31));
            weatherData.setDescription(CONDITIONS[random.nextInt(CONDITIONS.length)]);
            weatherData.setFavorite(favorites.contains(normalizedLocation));
            
            cityWeather.put(key, weatherData);
        }

        WeatherData weatherData = cityWeather.get(key);
        weatherData.setFavorite(favorites.contains(normalizedLocation));
        
        model.addAttribute("weatherData", weatherData);
        model.addAttribute("favorites", favorites);
        return "index";
    }

    @PostMapping("/favorite/add")
    public String addFavorite(@RequestParam String location, Model model) {
        if (location != null && !location.trim().isEmpty()) {
            String normalizedLocation = location.trim();
            if (!favorites.contains(normalizedLocation)) {
                favorites.add(normalizedLocation);
                
                String key = normalizedLocation.toLowerCase();
                if (cityWeather.containsKey(key)) {
                    WeatherData weatherData = cityWeather.get(key);
                    weatherData.setFavorite(true);
                    model.addAttribute("weatherData", weatherData);
                }
            }
        }
        model.addAttribute("favorites", favorites);
        return "index";
    }

    @PostMapping("/favorite/remove")
    public String removeFavorite(@RequestParam String location, Model model) {
        if (location != null && !location.trim().isEmpty()) {
            String normalizedLocation = location.trim();
            favorites.remove(normalizedLocation);
            
            String key = normalizedLocation.toLowerCase();
            if (cityWeather.containsKey(key)) {
                WeatherData weatherData = cityWeather.get(key);
                weatherData.setFavorite(false);
                model.addAttribute("weatherData", weatherData);
            }
        }
        model.addAttribute("favorites", favorites);
        return "index";
    }
}
