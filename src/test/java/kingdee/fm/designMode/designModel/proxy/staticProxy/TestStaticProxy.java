package kingdee.fm.designMode.designModel.proxy.staticProxy;

import kingdee.fm.designMode.proxy.staticProxy.proxy.UserDAOProxy;
import kingdee.fm.designMode.proxy.staticProxy.realSubject.UserDAOImpl;
import org.junit.jupiter.api.Test;


public class TestStaticProxy {

    @Test
    public void testStaticProxy(){
        //目标对象
        UserDAOImpl userDAO = new UserDAOImpl();

        //代理对象
        UserDAOProxy proxy = new UserDAOProxy(userDAO);

        proxy.save();

    }
}
