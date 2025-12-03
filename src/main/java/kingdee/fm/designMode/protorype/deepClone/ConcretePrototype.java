package kingdee.fm.designMode.protorype.deepClone;

import java.io.Serializable;

/**
 * 深克隆
 * */
public class ConcretePrototype implements Cloneable, Serializable {

    private Person person;

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public void show(){
        System.out.println("公民的姓名：" + person.getName());
    }

    public ConcretePrototype(){
        System.out.println("具体的原型对象创建完成！");

    }

    @Override
    public ConcretePrototype clone() throws CloneNotSupportedException{
        System.out.println("具体的原型对象复制成功！");
        return (ConcretePrototype) super.clone();
    }
}
