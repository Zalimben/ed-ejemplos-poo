package poo.ejemplos.TheWeatherStation;

import poo.ejemplos.TheWeatherStation.display.CurrentConditionDisplay;
import poo.ejemplos.TheWeatherStation.display.ForecastDisplay;
import poo.ejemplos.TheWeatherStation.display.HeatIndexDisplay;
import poo.ejemplos.TheWeatherStation.display.StatisticsDisplay;
import poo.ejemplos.TheWeatherStation.model.WeatherData;

public class WeatherStation {

    static void main(String[] args) {

        WeatherData weatherData = new WeatherData();

        CurrentConditionDisplay currentDisplay = new CurrentConditionDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);
        HeatIndexDisplay heatIndexDisplay = new HeatIndexDisplay(weatherData);

        System.out.println("-----------------------------------");
        weatherData.setMeasurements(80, 65, 30.4f);
        System.out.println("-----------------------------------");
        weatherData.setMeasurements(82, 70, 29.2f);
        System.out.println("-----------------------------------");
        weatherData.setMeasurements(78, 90, 29.2f);
        System.out.println("-----------------------------------");
    }

}