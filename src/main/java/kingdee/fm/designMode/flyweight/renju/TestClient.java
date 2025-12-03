package kingdee.fm.designMode.flyweight.renju;

import kingdee.fm.designMode.flyweight.renju.abstracts.GobangFlyweight;
import kingdee.fm.designMode.flyweight.renju.implement.GoBangFactory;

public class TestClient {

    public static void main(String[] args){
        //获取享元工厂对象
        GoBangFactory instance = GoBangFactory.getInstance();

        //获取3颗黑子
        GobangFlyweight b1 = instance.getGobang("black");
        GobangFlyweight b2 = instance.getGobang("black");
        GobangFlyweight b3 = instance.getGobang("black");

        System.out.println("判断两颗黑子之间是否相同：" + (b1==b2));

        //获取2颗白子
        GobangFlyweight w1 = instance.getGobang("white");
        GobangFlyweight w2 = instance.getGobang("white");

        System.out.println("判断两颗白子之间是否相同：" + (w1==w2));

        b1.display();
        b2.display();
        b3.display();
        w1.display();
        w2.display();
    }

}
