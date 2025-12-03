package kingdee.fm.designMode.factory.abstractFactory.implementsFactory;

import kingdee.fm.designMode.factory.abstractFactory.Transportation.Car;
import kingdee.fm.designMode.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.designMode.factory.abstractFactory.abstractClass.AbstractFactory;
import kingdee.fm.designMode.factory.abstractFactory.food.Bread;
import kingdee.fm.designMode.factory.abstractFactory.food.IFood;
import kingdee.fm.designMode.factory.abstractFactory.tool.Camera;
import kingdee.fm.designMode.factory.abstractFactory.tool.ITool;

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
