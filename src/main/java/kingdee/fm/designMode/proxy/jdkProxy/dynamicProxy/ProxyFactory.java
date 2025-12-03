package kingdee.fm.designMode.proxy.jdkProxy.dynamicProxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;


/**
 *  JDK动态代理的实现
 *  原理：动态代理利用了JDK的API动态在内存中构建代理对象，从而实现对目标对象的代理功能，因此也称JDK代理或者接口代理
 *  与静态代理的区别：
 *  （1）静态代理在编译时就已经是实现了，编译完成后代理类是一个实际的class文件；
 *  （2）动态代理是在运行时动态生成的，即编译完成后没有实际的class文件，而是在运行时动态生成类字节码，并加载到JVM中
 *
 *  JDK中生代理对象的类主要有java.lang.reflect.Proxy和java.lang.reflect.InvocationHandler
 *
 *  (1)java.lang.reflect.Proxy，主要方法为：
 *  //返回一个石磊接口的代理类实例，该接口可以将方法调用指派到指定的调用处理程序
 *  pulbic static Object newProxyInstance(
 *       //目标类使用的类加载器
 *       ClassLoader loader,
 *        //目标对象实现的接口类型
 *       Class<?>[]  classes,
 *       //事件处理器
 *       InvocationHandler h,
 *  )
 *
 *  (2)java.lang.reflect.InvocationHandler，主要方法为：
 *  //在代理实例上处理方法调用并返回结果
 *  public Object invoke(Object proxy, Method method, Object[] args) throws Throwable;
 *
 * */
public class ProxyFactory implements InvocationHandler {

    private Object target;

    public ProxyFactory(Object target){
        this.target = target;
    }

    public void beforeService(){
        System.out.println("invoke beforeService...");
    }

    public void afterService(){
        System.out.println("invoke afterService...");
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        //
        beforeService();

        System.out.println("invoke， method: " + method.getName());
        System.out.println("invoke， target: " + target.getClass());
        if(args != null){
            System.out.println("invoke， args: ");
            for (int i = 0; i < args.length; i++) {
                System.out.println("（" + i + "）：" + args[i]);
            }
        } else {
            System.out.println("invoke， args is null");
        }


        //
        Object object = method.invoke(target, args);

        //
        afterService();

        return object;
    }

    /**
     * JVM虚拟机对类的加载过程主要分为5个阶段：加载、验证、准备、解析、初始化
     *
     * 其中加载这一步骤就需要完成以下3件事：
     * （1）通过一个类的全限定名来获取定义此类的二进制字节流；
     * （2）将这个字节流所代表的静态存储结构转化为方法区的运行时数据对象；
     * （3）将内存中生成一个代表这个类的java.lang.class对象，作为方法去这个类的各种数据访问入口
     *
     * 由于JVM规范对这3点要求并不具体，所以实际的实现非常灵活，关于（1）点获取类的二进制流（所谓的字节码）就有3中途径：
     * 从本地获取字节码，从网络获取字节码，运行时计算生成
     *
     * 其中，运行时计算生成字节码，就是动态代理技术，即在java.lang.reflect.Proxy类中，就是用了ProxyGenerator.generateProxyClass来为特定接口生成形式为*$Proxy的代理类的二进制字节流；
     * 所以，动态代理技术就是想办法根据接口或者目标对象，计算出代理类的字节码，然后再加载到JVM中使用。
     * */
    public Object getProxyInstance(){
        //目标类使用的类加载器
        ClassLoader classLoader = target.getClass().getClassLoader();

        System.out.println("目标类使用的类加载器" + classLoader);

        //目标对象实现的接口类型
        Class<?>[]  classes = target.getClass().getInterfaces();

        if(classes != null){
            for (int i = 0; i < classes.length; i++) {
                System.out.println("目标对象实现的接口类型" + classes[i].getName());
            }
        }


        return Proxy.newProxyInstance(classLoader, classes, new ProxyFactory(target));
    }
}
