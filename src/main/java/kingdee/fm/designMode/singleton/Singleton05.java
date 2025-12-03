package kingdee.fm.designMode.singleton;


/**
 * 懒汉模式3：lazy loading
 * 多线程访问的时候，会有影响
 * 此时使用synchronized给方法体本身加上原子锁，看一下是否可以解决多线程访问是带来的单例不一致的问题
 * */

public class Singleton05 {

    private static Singleton05 INSTANCE;

    private Singleton05(){

    }


    public static Singleton05 getInstance() {
        if (INSTANCE == null){
            //试图通过减小同步的代码块的方式提高效率，试验结论确实无法保证单例
            synchronized (Singleton05.class) {
                try{
                    Thread.sleep(1);
                }catch (Exception e){
                    e.printStackTrace();
                }
                INSTANCE = new Singleton05();
            }
        }

        return INSTANCE;
    }


    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            //匿名内部类的方式实现多线程访问
            new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Singleton05.getInstance().hashCode());
                }
            }).start();
        }
    }
}
