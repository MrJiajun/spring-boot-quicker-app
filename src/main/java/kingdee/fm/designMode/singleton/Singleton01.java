package kingdee.fm.designMode.singleton;

/**
 * 把构造方法设置为私有的，让外部无法new这个对象，如果要实例化对象，必须通过getInstance接口调用
 * */

public class Singleton01 {

    private static final Singleton01 INSTANCE =  new Singleton01();

    private Singleton01(){

    }

    public static Singleton01 getInstance() {
        return INSTANCE;
    }

    public static void main(String[] args) {
        Singleton01 m1 = Singleton01.getInstance();
        Singleton01 m2 = Singleton01.getInstance();
        System.out.println(m1 == m2);
    }
}
