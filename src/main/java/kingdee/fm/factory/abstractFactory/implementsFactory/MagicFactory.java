package kingdee.fm.factory.abstractFactory.implementsFactory;

import kingdee.fm.factory.abstractFactory.Transportation.Broom;
import kingdee.fm.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.factory.abstractFactory.abstractClass.AbstractFactory;
import kingdee.fm.factory.abstractFactory.food.IFood;
import kingdee.fm.factory.abstractFactory.food.MushRoom;
import kingdee.fm.factory.abstractFactory.tool.ITool;
import kingdee.fm.factory.abstractFactory.tool.MagicStick;

public class MagicFactory extends AbstractFactory {
    @Override
    public IFood createFood() {
        return new MushRoom();
    }

    @Override
    public ITransportation createTransportation() {
        return new Broom();
    }

    @Override
    public ITool createTools() {
        return new MagicStick();
    }


}
