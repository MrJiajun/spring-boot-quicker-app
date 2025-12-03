package kingdee.fm.designMode.proxy.staticProxy.proxy;

import kingdee.fm.designMode.proxy.staticProxy.subject.IUserDAO;

/**
 *  代理类：提供与真实主题（realSubject包下）相同的接口，其内部含有对真实主题的引用，他可以在任何时候访问、控制或者拓展真实主题
 *
 * 静态代理对象userDAOProxy需要实现IUserDAO接口
 * */

public class UserDAOProxy implements IUserDAO {

    private IUserDAO traget;

    public UserDAOProxy(IUserDAO traget){
        this.traget = traget;
    }

    @Override
    public void save() {
        //在凡是调用前拓展额外功能
        beforService();

        traget.save();

        afterService();
    }

    protected void beforService(){
        System.out.println("beforService...");
        System.out.println("开启事务...");
    }


    protected void afterService(){
        System.out.println("afterService...");
        System.out.println("提交事务...");
    }
}
