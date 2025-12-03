package kingdee.fm.designMode.proxy.cglibProxy.realSubject;

import java.util.Collections;
import java.util.List;

public class UserServiceImpl {

    public List<UserInfo> findUserList(){

        return Collections.singletonList(new UserInfo("0001", "40226", "wangxuan", 28));
    }

}
