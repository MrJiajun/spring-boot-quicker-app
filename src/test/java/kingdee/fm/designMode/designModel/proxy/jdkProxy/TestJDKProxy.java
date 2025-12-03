package kingdee.fm.designMode.designModel.proxy.jdkProxy;

import kingdee.fm.designMode.proxy.jdkProxy.dynamicProxy.ProxyFactory;
import kingdee.fm.designMode.proxy.jdkProxy.realSubject.UserDAOImpl;
import kingdee.fm.designMode.proxy.jdkProxy.subject.IUserDAO;
import org.junit.jupiter.api.Test;

public class TestJDKProxy {

    /**
     * 测试方法
     * */
    @Test
    public void testJDKProxy(){

        IUserDAO target = new UserDAOImpl();

        System.out.println(target.getClass());

        IUserDAO jdkProxy = (IUserDAO) new ProxyFactory(target).getProxyInstance();

        System.out.println(jdkProxy.getClass());

        jdkProxy.save();
    }

}
