package kingdee.fm.designMode.proxy.jdkProxy;


import kingdee.fm.designMode.proxy.jdkProxy.dynamicProxy.ProxyFactory;
import kingdee.fm.designMode.proxy.jdkProxy.realSubject.UserDAOImpl;
import kingdee.fm.designMode.proxy.jdkProxy.subject.IUserDAO;

public class TestJDKProxy {

    /**
     * 测试方法
     * */
    public static void testJDKProxy(){

        IUserDAO target = new UserDAOImpl();

        System.out.println(target.getClass());

        IUserDAO jdkProxy = (IUserDAO) new ProxyFactory(target).getProxyInstance();

        System.out.println(jdkProxy.getClass());

        jdkProxy.save();
    }

    public static void main(String[] args) {
        testJDKProxy();
    }
}
