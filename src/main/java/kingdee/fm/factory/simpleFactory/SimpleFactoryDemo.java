package kingdee.fm.factory.simpleFactory;

import kingdee.fm.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.factory.abstractFactory.abstractClass.AbstractFactory;
import kingdee.fm.factory.abstractFactory.food.IFood;
import kingdee.fm.factory.abstractFactory.implementsFactory.MagicFactory;
import kingdee.fm.factory.abstractFactory.implementsFactory.ModernFactory;
import kingdee.fm.factory.abstractFactory.tool.ITool;
import kingdee.fm.factory.simpleFactory.factory.BroomFactory;
import kingdee.fm.factory.simpleFactory.factory.CarFactory;
import kingdee.fm.factory.simpleFactory.factory.PlaneFactory;
import kingdee.fm.factory.simpleFactory.interfaces.Transportation;

/*
* 简单工厂方法
* 形容词用接口
* 名词用抽象类
* */
public class SimpleFactoryDemo {

    public static void main(String[] args) {

        Transportation transportation = new CarFactory().Create();
        transportation.move();

        transportation = new BroomFactory().Create();
        transportation.move();

        transportation = new PlaneFactory().Create();
        transportation.move();
    }

}
