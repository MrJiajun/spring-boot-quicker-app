package kingdee.fm.designMode.singleton;


/**
 * 懒汉模式2：lazy loading
 * 多线程访问的时候，会有影响
 * 此时使用synchronized给方法体本身加上原子锁，多线程在访问单例对象时的会申请拿到锁对象，可以解决多线程访问单例的问题，但是却带来了性能下降的劣势
 * */

public class Singleton04 {

    private static Singleton04 INSTANCE;

    private Singleton04(){

    }


    public static synchronized Singleton04 getInstance() {
        if (INSTANCE == null){
            try{
                Thread.sleep(3);
            }catch (Exception e){

            }

            INSTANCE = new Singleton04();
        }

        return INSTANCE;
    }


    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            //匿名内部类的方式实现多线程访问
            new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Singleton04.getInstance().hashCode());
                }
            }).start();
        }
    }
}
