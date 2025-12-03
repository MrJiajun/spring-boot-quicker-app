package kingdee.fm.designMode.observer.demo.concreteobserver;

import kingdee.fm.designMode.observer.demo.obsrver.Observer;

public class ConcreteObserverTwo implements Observer {

    @Override
    public void update() {
        System.out.println("ConcreteObserverTwo 得到通知！");
    }
}
