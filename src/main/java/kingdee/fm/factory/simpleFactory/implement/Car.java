package kingdee.fm.factory.simpleFactory.implement;


import kingdee.fm.factory.simpleFactory.interfaces.Transportation;

public class Car  implements Transportation {
    @Override
    public void move() {
        System.out.println("Car move");
    }
}
