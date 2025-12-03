package kingdee.fm.designMode.singleton;


/**
 * 懒汉模式1：lazy loading
 * 多线程访问的时候，会有影响
 * */

public class Singleton03 {

    //final必须初始化对象，所以不能添加fianl修饰符
    private static Singleton03 INSTANCE;

    private Singleton03(){

    }

    public static Singleton03 getInstance() {
        if(INSTANCE == null){
            try{
                Thread.sleep(3);
            }catch (Exception e){
                e.printStackTrace();
            }

            INSTANCE = new Singleton03();
        }

        return INSTANCE;
    }


    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            //匿名内部类的方式实现多线程访问
            new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Singleton03.getInstance().hashCode());
                }
            }).start();
        }
    }
}
