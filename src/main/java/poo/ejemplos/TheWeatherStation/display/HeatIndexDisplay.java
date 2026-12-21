package poo.ejemplos.TheWeatherStation.display;

import poo.ejemplos.TheWeatherStation.observer.Observer;
import poo.ejemplos.TheWeatherStation.model.WeatherData;

public class HeatIndexDisplay implements Observer, DisplayElement {

    private WeatherData weatherData;

    public HeatIndexDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update() {
        display();
    }

    @Override
    public void display() {
        System.out.println("Heat Index: " + calculateHeatIndex());
    }

    private float calculateHeatIndex() {
        // Simplified heat index calculation (replace with actual formula if needed)
        return weatherData.temperature() * 0.8f + weatherData.humidity() * 0.2f;
    }
}
