package kingdee.fm.designMode.proxy.staticProxy;


import kingdee.fm.designMode.proxy.staticProxy.proxy.UserDAOProxy;
import kingdee.fm.designMode.proxy.staticProxy.realSubject.UserDAOImpl;

/**
 * 静态代理测试类
 * */
public class TestStaticProxy {

    /**
     * 测试方法
     * */
    public static void testStaticProxy(){
        //目标对象
        UserDAOImpl userDAO = new UserDAOImpl();

        //代理对象
        UserDAOProxy proxy = new UserDAOProxy(userDAO);

        proxy.save();

    }

    public static void main(String[] args) {
        testStaticProxy();
    }

}
