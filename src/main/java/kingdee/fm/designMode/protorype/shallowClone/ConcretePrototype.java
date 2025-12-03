package kingdee.fm.designMode.protorype.shallowClone;

/**
 * 浅克隆
 * */
public class ConcretePrototype implements Cloneable{

    public ConcretePrototype(){
        System.out.println("具体的原型对象创建完成！");
    }

    @Override
    public ConcretePrototype clone() throws CloneNotSupportedException{
        System.out.println("具体的原型对象复制成功！");
        return (ConcretePrototype) super.clone();
    }
}
