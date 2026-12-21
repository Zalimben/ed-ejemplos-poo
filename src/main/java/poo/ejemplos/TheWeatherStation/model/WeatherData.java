package poo.ejemplos.TheWeatherStation.model;

import java.util.ArrayList;
import java.util.List;
import poo.ejemplos.TheWeatherStation.observer.Observer;
import poo.ejemplos.TheWeatherStation.observer.Subject;

public class WeatherData implements Subject {

    private float temperature;
    private float humidity;
    private float pressure;

    private List<Observer> observers;

    public WeatherData(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        observers = new ArrayList<>();
    }

    public WeatherData() {
        observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    public void measurementsChanged() {
        notifyObservers();
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    public float temperature() {
        return temperature;
    }

    public float humidity() {
        return humidity;
    }

    public float pressure() {
        return pressure;
    }
}
