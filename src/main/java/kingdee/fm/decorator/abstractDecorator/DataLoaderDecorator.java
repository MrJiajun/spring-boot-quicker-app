package kingdee.fm.decorator.abstractDecorator;

import kingdee.fm.decorator.abstractComponent.DataLoader;


/**
 * 抽象装饰类
 * */
public class DataLoaderDecorator implements DataLoader {

    private DataLoader wrapper;

    public DataLoaderDecorator(DataLoader wrapper){
        this.wrapper = wrapper;
    }

    @Override
    public String read() {
        return wrapper.read();
    }

    @Override
    public void write(String data) {
        wrapper.write(data);
    }
}
