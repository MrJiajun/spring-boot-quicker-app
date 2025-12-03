package kingdee.fm.designMode.strategy.demo;

import kingdee.fm.designMode.strategy.demo.stragtegy.ConcreteStrategyA;
import kingdee.fm.designMode.strategy.demo.stragtegy.Context;
import kingdee.fm.designMode.strategy.demo.stragtegy.Strategy;

public class StragtegyTestClass {

    public static void main(String[] args) {
        Strategy A = new ConcreteStrategyA();

        //可以在运行是指定类型，通过配置文件+反射机制实现
        Context context = new Context(A);
        context.algorithm();
    }

}
