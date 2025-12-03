package kingdee.fm.designMode.designModel.proxy.cglibProxy;


//import kingdee.fm.designMode.proxy.cglibProxy.cglibProxyFactory.UserLogProxy;
import kingdee.fm.designMode.proxy.cglibProxy.realSubject.UserInfo;
import kingdee.fm.designMode.proxy.cglibProxy.realSubject.UserServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestCgLibProxy {

    /**
     * 测试方法
     * */
    @Test
    public void testCgLibProxy(){
        //目标对象
        UserServiceImpl userService = new UserServiceImpl();
        System.out.println(userService.getClass());

        //代理对象
//        UserServiceImpl proxy = (UserServiceImpl) new UserLogProxy(userService).getLogProxy();
//        System.out.println(proxy.getClass());
//
//        List<UserInfo> userInfoList = proxy.findUserList();
//        System.out.println("用户信息：" + userInfoList);

    }

}
