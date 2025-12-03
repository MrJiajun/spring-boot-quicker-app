package kingdee.fm.designMode.protorype.deepClone;


/**
 * person1与person2是同一对象，这是浅克隆的效果，也就是对具体原型类型中的引用数据类型的属性进行引用的复制
 * 如果有需求场景中不允许共享同一对象，那么就需要使用深拷贝，如果想进行深拷贝，需要使用到对象序列化流（对象序列化之后，再进行反序列化获取到的是不同对象）
 * */
public class ShallowCloneTest {
    public static void main(String[] args) throws Exception {
        ConcretePrototype c1 = new ConcretePrototype();
        Person person1 = new Person("鹏城杰森");
        c1.setPerson(person1);

        ConcretePrototype c2 = c1.clone();
        Person person2 = c2.getPerson();
        person2.setName("峰哥亡命天涯");

        System.out.println("对象c1和c2是同一对象吗？" + (c1 == c2));
        c1.show();
        c2.show();
    }
}
