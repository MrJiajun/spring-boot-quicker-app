package kingdee.fm.factory.simpleFactory.factory;

import kingdee.fm.factory.simpleFactory.implement.Car;
import kingdee.fm.factory.simpleFactory.interfaces.Transportation;

public class CarFactory {

    public Transportation Create(){
        System.out.println("a Car has be created!");
        return new Car();
    }
}
