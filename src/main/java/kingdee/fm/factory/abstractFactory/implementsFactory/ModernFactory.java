package kingdee.fm.factory.abstractFactory.implementsFactory;

import kingdee.fm.factory.abstractFactory.Transportation.Car;
import kingdee.fm.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.factory.abstractFactory.abstractClass.AbstractFactory;
import kingdee.fm.factory.abstractFactory.food.Bread;
import kingdee.fm.factory.abstractFactory.food.IFood;
import kingdee.fm.factory.abstractFactory.tool.Camera;
import kingdee.fm.factory.abstractFactory.tool.ITool;

public class ModernFactory extends AbstractFactory {
    @Override
    public IFood createFood() {
        return new Bread();
    }

    @Override
    public ITransportation createTransportation() {
        return new Car();
    }

    @Override
    public ITool createTools() {
        return new Camera();
    }
}
