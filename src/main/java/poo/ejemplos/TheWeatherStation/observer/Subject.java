package poo.ejemplos.TheWeatherStation.observer;

public interface Subject {

    /**
     * Registers an observer to receive updates from the subject.
     *
     * @param o the observer to be registered
     */
    void registerObserver(Observer o);


    /**
     * Removes an observer from receiving updates from the subject.
     *
     * @param o the observer to be removed
     */
    void removeObserver(Observer o);

    /**
     * Notifies all registered observers of a change in the subject's state.
     */
    void notifyObservers();

}
