package kingdee.fm.designMode.proxy.staticProxy.subject;

/**
 *  抽象主题（subject）类：声明了真实主题和代理主题的共同接口，这样就可以保证任何使用真实主题的地方都可以使用代理主题，客户端一般针对抽象主题类进行编程
 *
 *  接口类：IUserDAO，本次范例为静态代理的模式
 *  1、优点：可以在不修改目标对象的前提下拓展目标对象的功能；
 *  2、缺点：（1）冗余，由于代理对象要实现与目标对象一致的接口，会产生过多的代理类；（2）不易维护，一旦接口增加方法，目标对象与代理对象都要进行修改
 */

public interface IUserDAO {

    public void save();
}
