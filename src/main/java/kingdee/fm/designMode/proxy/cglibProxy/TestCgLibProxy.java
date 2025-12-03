package kingdee.fm.designMode.proxy.cglibProxy;


//import kingdee.fm.designMode.proxy.cglibProxy.cglibProxyFactory.UserLogProxy;
import kingdee.fm.designMode.proxy.cglibProxy.realSubject.UserInfo;
import kingdee.fm.designMode.proxy.cglibProxy.realSubject.UserServiceImpl;

import java.util.List;

public class TestCgLibProxy {

    /**
     * 测试方法
     * */

    public static void testCgLibProxy(){
        //目标对象
        UserServiceImpl userService = new UserServiceImpl();
        System.out.println(userService.getClass());

        //代理对象
        //UserServiceImpl proxy = (UserServiceImpl) new UserLogProxy(userService).getLogProxy();
        //System.out.println(proxy.getClass());

//        List<UserInfo> userInfoList = proxy.findUserList();
//        for (int i = 0; i < userInfoList.size(); i++) {
//            UserInfo userInfo = userInfoList.get(i);
//            System.out.println("用户信息：" + userInfo.getName() + ", age:" + userInfo.getAge()+ ", number:" + userInfo.getNumber());
//        }
    }

    public static void main(String[] args) {
        testCgLibProxy();
    }

}
