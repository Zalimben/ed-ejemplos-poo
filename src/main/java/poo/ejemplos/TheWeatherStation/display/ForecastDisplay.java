package poo.ejemplos.TheWeatherStation.display;

import poo.ejemplos.TheWeatherStation.observer.Observer;
import poo.ejemplos.TheWeatherStation.model.WeatherData;

public class ForecastDisplay implements Observer, DisplayElement {

    private float pressure;

    private float oldPressure;

    private WeatherData weatherData;

    public ForecastDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.pressure = weatherData.pressure();
        this.oldPressure = weatherData.pressure();
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update() {
        this.oldPressure = this.pressure;
        this.pressure = weatherData.pressure();
        display();
    }

    @Override
    public void display() {
        System.out.println("Pressure Change: " + Math.round(this.pressure - this.oldPressure));
    }
}
