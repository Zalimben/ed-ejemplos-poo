package poo.ejemplos.TheWeatherStation.display;

import poo.ejemplos.TheWeatherStation.observer.Observer;
import poo.ejemplos.TheWeatherStation.model.WeatherData;

public class StatisticsDisplay implements Observer, DisplayElement {

    private float VARIABLE_TEMPERATURE = 10f;
    private WeatherData weatherData;

    public StatisticsDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update() {
        display();
    }

    @Override
    public void display() {
        System.out.printf("Avg/Max/Min Temperature: %.1f/%d/%d F degrees\n",
            this.weatherData.temperature(),
            Math.round(this.weatherData.temperature() + this.VARIABLE_TEMPERATURE),
            Math.round(this.weatherData.temperature() - this.VARIABLE_TEMPERATURE));
    }
}
