package kingdee.fm.designMode.aggregate.demo;

public interface Iterator<E> {

    public boolean hasNext();

    public void next();

    E getCurrentElement();

}
