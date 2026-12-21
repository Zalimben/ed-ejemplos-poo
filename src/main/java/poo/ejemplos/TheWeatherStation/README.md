# The Weather Station

Este ejemplo demuestra el **patrón Observer** mediante una estación meteorológica que
publica cambios en sus mediciones y varias pantallas que reciben esas actualizaciones.

El proyecto está basado en el ejemplo clásico de la estación meteorológica de
*Head First Design Patterns*.

## Objetivo

`WeatherData` mantiene los datos meteorológicos y actúa como sujeto. Cada pantalla
implementa `Observer` y se registra en el sujeto para ser notificada cuando cambian las
mediciones.

Esto permite agregar o quitar pantallas sin modificar `WeatherData`: las pantallas
dependen de la interfaz `Observer`, no de implementaciones concretas de otras pantallas.

## Patrones y conceptos utilizados

- **Observer:** establece una relación de uno a muchos entre `WeatherData` y las pantallas.
- **Interfaces:** `Subject`, `Observer` y `DisplayElement` definen los contratos del ejemplo.
- **Bajo acoplamiento:** el sujeto conoce únicamente a objetos que implementan `Observer`.
- **Polimorfismo:** todas las pantallas pueden almacenarse y notificarse a través de la interfaz
  `Observer`.

## Clases principales

| Clase | Responsabilidad |
| --- | --- |
| `WeatherData` | Guarda temperatura, humedad y presión; registra observadores y los notifica. |
| `Subject` | Define el contrato para registrar, quitar y notificar observadores. |
| `Observer` | Define el método `update()` que ejecuta cada observador al recibir cambios. |
| `DisplayElement` | Define el método `display()` para mostrar el estado de una pantalla. |
| `CurrentConditionDisplay` | Muestra la temperatura y la humedad actuales. |
| `StatisticsDisplay` | Muestra un promedio, máximo y mínimo de temperatura calculados a partir del dato recibido. |
| `ForecastDisplay` | Muestra el cambio de presión respecto a la medición anterior. |
| `HeatIndexDisplay` | Muestra un índice simplificado calculado con temperatura y humedad. |
| `ThirdPartyDisplay` | Pantalla adicional que muestra las tres mediciones disponibles. |
| `WeatherStation` | Configura el sujeto y las pantallas, y ejecuta las mediciones de ejemplo. |

## Funcionamiento

1. Se crea una instancia de `WeatherData`.
2. Cada pantalla se construye con una referencia al sujeto.
3. El constructor de la pantalla la registra mediante `registerObserver()`.
4. `WeatherStation` llama a `setMeasurements()` con nuevos datos.
5. `WeatherData` actualiza sus atributos y llama a `notifyObservers()`.
6. Cada observador recibe `update()` y obtiene las mediciones mediante los métodos de acceso.
7. La pantalla realiza su cálculo o presentación mediante `display()`.

## Ejecución

El punto de entrada es `poo.ejemplos.TheWeatherStation.WeatherStation`. Al ejecutarlo, el
programa crea las pantallas y modifica las mediciones tres veces:

```text
80 F, 65% humedad, presión 30.4
82 F, 70% humedad, presión 29.2
78 F, 90% humedad, presión 29.2
```

Cada cambio produce una salida de todas las pantallas registradas.

## Ejemplo de extensión

Para agregar una nueva pantalla:

1. Cree una clase que implemente `Observer` y `DisplayElement`.
2. Guarde una referencia a `WeatherData`.
3. Regístrese en el sujeto dentro del constructor.
4. Obtenga las mediciones en `update()` y muéstrelas en `display()`.

Después puede crear la pantalla en `WeatherStation`:

```java
ThirdPartyDisplay thirdPartyDisplay =
    new ThirdPartyDisplay(weatherData);
```

La nueva clase no necesita modificar `WeatherData`, aunque puede registrarse y retirarse
mediante `registerObserver()` y `removeObserver()`.

