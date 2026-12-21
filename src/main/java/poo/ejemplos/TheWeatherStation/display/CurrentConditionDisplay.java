package poo.ejemplos.TheWeatherStation.display;

import poo.ejemplos.TheWeatherStation.observer.Observer;
import poo.ejemplos.TheWeatherStation.model.WeatherData;

public class CurrentConditionDisplay implements Observer, DisplayElement {

    private float temperature;
    private float humidity;

    private WeatherData weatherData;

    public CurrentConditionDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.humidity = weatherData.humidity();
        this.temperature = weatherData.temperature();
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update() {
        this.temperature = weatherData.temperature();
        this.humidity = weatherData.humidity();
        display();
    }

    @Override
    public void display() {
        System.out.println("Current Conditions: " + temperature + "F degrees and " + humidity + "% humidity");
    }
}
