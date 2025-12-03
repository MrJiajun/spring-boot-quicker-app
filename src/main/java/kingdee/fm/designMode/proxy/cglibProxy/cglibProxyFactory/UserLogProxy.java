//package kingdee.fm.designMode.proxy.cglibProxy.cglibProxyFactory;
//
//import net.sf.cglib.proxy.Enhancer;
//import net.sf.cglib.proxy.MethodInterceptor;
//import net.sf.cglib.proxy.MethodProxy;
//
//import java.lang.reflect.Method;
//import java.text.SimpleDateFormat;
//import java.util.Calendar;
//
//public class UserLogProxy implements MethodInterceptor {
//
//    private Object target;
//
//    public UserLogProxy(Object target){
//        this.target = target;
//    }
//
//    public Object getLogProxy(){
//        //增强器类，用来创建动态代理类
//        Enhancer en = new Enhancer();
//
//        //设置代理类的父类字节码对象
//        en.setSuperclass(target.getClass());
//
//        //设置回调：对于代理类上所有的方法的回调，都会调用callBack，而callBack则需要实现intercept()方法进行拦截
//        en.setCallback(this);
//
//        //创建动态代理对象并返回
//        return en.create();
//    }
//
//    /**
//     *  实现回调
//     *
//     * */
//    @Override
//    public Object intercept(Object o, Method method, Object[] args, MethodProxy methodProxy) throws Throwable {
//
//        Calendar calendar = Calendar.getInstance();
//
//        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//        System.out.println(formatter.format(calendar.getTime()) + "[" + method.getName() + "]查询用户信息....");
//
//        Object object = methodProxy.invokeSuper(o, args);
//
//        return object;
//    }
//}
