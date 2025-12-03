package kingdee.fm.factory.simpleFactory.factory;


import kingdee.fm.factory.simpleFactory.implement.Broom;
import kingdee.fm.factory.simpleFactory.interfaces.Transportation;

public class BroomFactory {

    public Transportation Create(){
        System.out.println("a Broom has be created!");
        return new Broom();
    }
}
