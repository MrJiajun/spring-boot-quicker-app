package kingdee.fm.designMode.singleton;


/**
 * 枚举单例：枚举的写法
 * 不仅可以解决线程同步问题，还可以防止反序列化的问题
 * Effective Java中推荐的写法
 * 为什么要在单例的时候防止序列化和反序列化：
 * 枚举类不会被反序列化的原因：枚举类没有构造方法
 * */

public enum Singleton08 {

    INSTANCE;

    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            //匿名内部类的方式实现多线程访问
            new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Singleton08.INSTANCE.hashCode());
                }
            }).start();
        }
    }
}
