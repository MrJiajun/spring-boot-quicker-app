package kingdee.fm.factory.simpleFactory.implement;

import kingdee.fm.factory.simpleFactory.interfaces.Transportation;

public class Broom implements Transportation {

    @Override
    public void move() {
        System.out.println("Broom move");
    }
}
