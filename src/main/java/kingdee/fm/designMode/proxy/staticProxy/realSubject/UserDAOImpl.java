package kingdee.fm.designMode.proxy.staticProxy.realSubject;

import kingdee.fm.designMode.proxy.staticProxy.subject.IUserDAO;

/**
 *  真实主题（realSubject）类：实现了抽象主题中的具体业务，是代理对象所代表的真实对象，是最终要引用的对象。
 *
 *  目标对象：UserDAOImpl
 * */
public class UserDAOImpl implements IUserDAO {

    @Override
    public void save() {
        System.out.println("UserDAOImpl to save ...");
        System.out.println("保存目标数据");
    }
}
