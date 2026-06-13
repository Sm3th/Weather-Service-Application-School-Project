package com.weatherapp.model;

import lombok.Data;

@Data
public class WeatherData {
    private String location;
    private double temperature;
    private String description;
    private int humidity;
    private int windSpeed;
    private boolean favorite;

    // Default constructor
    public WeatherData() {}
}
