package kingdee.fm.designMode.aggregate.demo;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class ConcreteIterator<E> implements Iterator {

    //游标
    private int cursor;

    //容器
    ArrayList<E> arrayList;

    public ConcreteIterator(ArrayList<E> arrayList){
        this.cursor = 0;
        this.arrayList = arrayList;
    }

    @Override
    public boolean hasNext() {
        return cursor != arrayList.size();
    }

    @Override
    public void next() {
        cursor++;
    }

    @Override
    public E getCurrentElement() {
        if(cursor >= arrayList.size()){
            throw new NoSuchElementException();
        }

        return arrayList.get(cursor);
    }
}
