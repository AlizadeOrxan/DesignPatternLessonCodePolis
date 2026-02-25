package DesignPatterns.observer;

import java.util.ArrayList;
import java.util.List;

public class Channel {

    List<Observer> observers = new ArrayList<>();

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void sendAll(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
