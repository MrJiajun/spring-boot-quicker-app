package kingdee.fm.observer.demo.concreteobserver;

import kingdee.fm.observer.demo.obsrver.Observer;

public class ConcreteObserverOne implements Observer {

    @Override
    public void update() {
        System.out.println("ConcreteObserverOne 得到通知！");
    }
}
