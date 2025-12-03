package kingdee.fm.designMode.singleton;


/**
 * 懒汉模式4：lazy loading
 * 缩小代码加索，并采用双重检查法，保证懒加载和性能优化
 * */

public class Singleton06 {

    private static Singleton06 INSTANCE;

    private Singleton06(){

    }


    public static Singleton06 getInstance() {
        if (INSTANCE == null){
            //双重检查法
            synchronized (Singleton06.class) {
                if (INSTANCE == null){
                    try{
                        Thread.sleep(1);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    INSTANCE = new Singleton06();
                }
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
                    System.out.println(Singleton06.getInstance().hashCode());
                }
            }).start();
        }
    }
}
