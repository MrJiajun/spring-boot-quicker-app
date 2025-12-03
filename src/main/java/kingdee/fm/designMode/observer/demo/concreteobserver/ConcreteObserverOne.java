package kingdee.fm.designMode.observer.demo.concreteobserver;

import kingdee.fm.designMode.observer.demo.obsrver.Observer;

public class ConcreteObserverOne implements Observer {

    @Override
    public void update() {
        System.out.println("ConcreteObserverOne 得到通知！");
    }
}
