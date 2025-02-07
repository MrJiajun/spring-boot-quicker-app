package kingdee.fm.factory.duotai;

import kingdee.fm.factory.duotai.implement.Broom;
import kingdee.fm.factory.duotai.implement.Car;
import kingdee.fm.factory.duotai.implement.Plane;
import kingdee.fm.factory.duotai.interfaces.ITransportation;

/*
* 任意定制交通工具
* 继承Moveable接口，实现接口方法
* */
public class DtaiDemo {

    public static void main(String[] args) {

        ITransportation m = new Car();
        m.move();

        m = new Plane();
        m.move();

        m = new Broom();
        m.move();
    }

}
