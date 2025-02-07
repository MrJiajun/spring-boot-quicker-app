package kingdee.fm.factory.simpleFactory.implement;

import kingdee.fm.factory.simpleFactory.interfaces.Transportation;

public class Plane implements Transportation {
    @Override
    public void move() {
        System.out.println("Plane move");
    }
}
