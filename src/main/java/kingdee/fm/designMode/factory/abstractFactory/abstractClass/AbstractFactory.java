package kingdee.fm.designMode.factory.abstractFactory.abstractClass;

import kingdee.fm.designMode.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.designMode.factory.abstractFactory.food.IFood;
import kingdee.fm.designMode.factory.abstractFactory.tool.ITool;

public abstract class AbstractFactory {

    public abstract IFood createFood();

    public abstract ITransportation createTransportation();

    public abstract ITool createTools();
}
