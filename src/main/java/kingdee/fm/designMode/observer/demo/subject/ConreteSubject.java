package kingdee.fm.designMode.observer.demo.subject;

import kingdee.fm.designMode.observer.demo.obsrver.Observer;

import java.util.ArrayList;

public class ConreteSubject implements Subject{

    private ArrayList<Observer> observers = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObserver() {
        for (Observer obs: observers) {
            obs.update();
        }
    }
}
