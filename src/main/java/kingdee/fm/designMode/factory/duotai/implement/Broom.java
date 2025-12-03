package kingdee.fm.factory.duotai.implement;

import kingdee.fm.factory.duotai.interfaces.ITransportation;

public class Broom implements ITransportation {

    @Override
    public void move() {
        System.out.println("Broom move");
    }
}
