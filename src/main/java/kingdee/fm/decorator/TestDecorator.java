package kingdee.fm.decorator;

import kingdee.fm.decorator.abstractDecorator.DataLoaderDecorator;
import kingdee.fm.decorator.concreteComponent.BaseFileDataLoader;

public class TestDecorator {

    public static void main(String[] args) {
        String info = "name:wxx,age:26,number:004002026";
        DataLoaderDecorator decorator = new DataLoaderDecorator(new BaseFileDataLoader("demo.txt"));
        decorator.write(info);

        String data = decorator.read();
        System.out.println(data);
    }

}
