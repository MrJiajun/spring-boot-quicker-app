package kingdee.fm.designMode.factory.abstractFactory.implementsFactory;

import kingdee.fm.designMode.factory.abstractFactory.Transportation.Broom;
import kingdee.fm.designMode.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.designMode.factory.abstractFactory.abstractClass.AbstractFactory;
import kingdee.fm.designMode.factory.abstractFactory.food.IFood;
import kingdee.fm.designMode.factory.abstractFactory.food.MushRoom;
import kingdee.fm.designMode.factory.abstractFactory.tool.ITool;
import kingdee.fm.designMode.factory.abstractFactory.tool.MagicStick;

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
