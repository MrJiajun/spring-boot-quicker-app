package kingdee.fm.designMode.observer.demo;

import kingdee.fm.designMode.observer.demo.concreteobserver.ConcreteObserverOne;
import kingdee.fm.designMode.observer.demo.concreteobserver.ConcreteObserverTwo;
import kingdee.fm.designMode.observer.demo.subject.ConreteSubject;

public class TestClient {

    public static void main(String[] args) {
        //创建目标类（被观察者）
        ConreteSubject subject = new ConreteSubject();

        //注册观察者类，可以注册多个
        subject.attach(new ConcreteObserverOne());
        subject.attach(new ConcreteObserverTwo());

        //具体主题的内部状态发生改变时，给所有注册过的观察者发送通知
        subject.notifyObserver();
    }
}
