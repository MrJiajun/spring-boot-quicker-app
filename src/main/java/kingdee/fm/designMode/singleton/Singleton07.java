package kingdee.fm.designMode.singleton;


/**
 * 静态内部类的写法
 * 由JVM来保证多线程安全，JVM加载一个Class的时候只加载一次
 * 外部类加载类时不会加载内部类，这样可以实现懒加载
 * PS：最完美的单例写法之一
 * */

public class Singleton07 {

    private Singleton07(){

    }

    //定义一个Singleton07Hodler的私有静态内部类，在静态内部类中去实例化对象
    private static class Singleton07Hodler{
        private final static Singleton07 INSTANCE = new Singleton07();
    }

    public static Singleton07 getInstance() {
        return Singleton07Hodler.INSTANCE;
    }

    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            //匿名内部类的方式实现多线程访问
            new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Singleton07.getInstance().hashCode());
                }
            }).start();
        }
    }
}
