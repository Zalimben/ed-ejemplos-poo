package poo.ejemplos.TheWeatherStation.display;

import poo.ejemplos.TheWeatherStation.observer.Observer;
import poo.ejemplos.TheWeatherStation.model.WeatherData;

public class ThirdPartyDisplay implements Observer, DisplayElement {

    private WeatherData weatherData;

    public ThirdPartyDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update() {
        display();
    }

    @Override
    public void display() {
        System.out.println("Third Party Display:");
        System.out.println("Temperature: " + weatherData.temperature());
        System.out.println("Humidity: " + weatherData.humidity());
        System.out.println("Pressure: " + weatherData.pressure());
    }
}
