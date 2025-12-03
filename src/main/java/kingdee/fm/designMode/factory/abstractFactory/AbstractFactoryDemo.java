package kingdee.fm.designMode.factory.abstractFactory;

import kingdee.fm.designMode.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.designMode.factory.abstractFactory.abstractClass.AbstractFactory;
import kingdee.fm.designMode.factory.abstractFactory.food.IFood;
import kingdee.fm.designMode.factory.abstractFactory.implementsFactory.MagicFactory;
import kingdee.fm.designMode.factory.abstractFactory.implementsFactory.ModernFactory;
import kingdee.fm.designMode.factory.abstractFactory.tool.ITool;

/*
* 抽象工厂方法
* 形容词用接口
* 名词用抽象类
* */
public class AbstractFactoryDemo {

    public static void main(String[] args) {
        AbstractFactory factory = new ModernFactory();

        ITransportation transportation = factory.createTransportation();
        transportation.run();

        IFood food = factory.createFood();
        food.eat();

        ITool tool = factory.createTools();
        tool.action();

        factory = new MagicFactory();

        transportation = factory.createTransportation();
        transportation.run();

        food = factory.createFood();
        food.eat();

        tool = factory.createTools();
        tool.action();


    }

}
