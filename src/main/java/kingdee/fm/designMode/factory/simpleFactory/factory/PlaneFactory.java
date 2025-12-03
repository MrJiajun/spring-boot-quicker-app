package kingdee.fm.factory.simpleFactory.factory;

import kingdee.fm.factory.simpleFactory.implement.Plane;
import kingdee.fm.factory.simpleFactory.interfaces.Transportation;

public class PlaneFactory {

    public Transportation Create(){
        System.out.println("a Plane has be created!");
        return new Plane();
    }
}
