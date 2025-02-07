package kingdee.fm.factory.abstractFactory.abstractClass;

import kingdee.fm.factory.abstractFactory.Transportation.ITransportation;
import kingdee.fm.factory.abstractFactory.food.IFood;
import kingdee.fm.factory.abstractFactory.tool.ITool;

public abstract class AbstractFactory {

    public abstract IFood createFood();

    public abstract ITransportation createTransportation();

    public abstract ITool createTools();
}
