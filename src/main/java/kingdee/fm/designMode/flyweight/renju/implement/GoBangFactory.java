package kingdee.fm.designMode.flyweight.renju.implement;

import kingdee.fm.designMode.flyweight.renju.abstracts.GobangFlyweight;

import java.util.HashMap;
import java.util.Map;

public class GoBangFactory {

    private static GoBangFactory factory = new GoBangFactory();

    private static Map<String, GobangFlyweight> pool;

    private GoBangFactory(){
        pool = new HashMap<String, GobangFlyweight>();
        GobangFlyweight black = new BlackGobang();
        GobangFlyweight white = new WhiteGobang();
        pool.put("black", black);
        pool.put("white", white);
    }


    //返回享元工厂的唯一单例
    public static final GoBangFactory getInstance(){
        return SingletonHolder.INSTANCE;
    }

    //静态内部类--单例
    private static class SingletonHolder{
        private static final GoBangFactory INSTANCE = new GoBangFactory();
    }

    //通过key获取集合中的享元对象
    public GobangFlyweight getGobang(String key){
        return pool.get(key);
    }

}
