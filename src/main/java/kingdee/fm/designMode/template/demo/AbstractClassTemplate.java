package kingdee.fm.designMode.template.demo;

/**
 * 模板方法模式
 *
 * 一种基于继承的代码复用技术，它是一种行为模式。模板方法模式其结构中只存在于父类于子类之间的继承关系
 *
 * 模板方法的作用主要是提高程序的复用性和拓展性：
 * （1）复用性：所有子类可以复用父类中提供的模板方法代码
 * （2）拓展性：框架通过模板模式体哦概念股功能拓展点，让框架用户可以在不修改框架源码的情况下，基于拓展点定制化框架的功能
 *
 * */
public abstract class AbstractClassTemplate {

    public void step1(String key){
        System.out.println("在模板类中->执行步骤1");
        if(step2(key)){
            step3(key);
        }else {
            step4(key);
        }

        step5(key);
    }


    public boolean step2(String key){
        System.out.println("在模板类中->执行步骤2");
        if("x".equals(key)){
            return true;
        } else {
            return false;
        }
    }

    abstract  public void step3(String key);

    abstract  public void step4(String key);

    public void step5(String key){
        System.out.println("在模板类中->执行步骤5");
    }

    public void run(String key){
        step1(key);
    }
}
