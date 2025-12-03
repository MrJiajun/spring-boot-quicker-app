package kingdee.fm.designMode.observer.demo.subject;

import kingdee.fm.designMode.observer.demo.obsrver.Observer;

public interface Subject {
    public void attach(Observer observer);

    public void detach(Observer observer);

    public void notifyObserver();

}
