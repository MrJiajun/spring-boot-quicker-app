package kingdee.fm.designMode.protorype.deepClone;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * person1与person2是同一对象，这是浅克隆的效果，也就是对具体原型类型中的引用数据类型的属性进行引用的复制
 * 如果有需求场景中不允许共享同一对象，那么就需要使用深拷贝，如果想进行深拷贝，需要使用到对象序列化流（对象序列化之后，再进行反序列化获取到的是不同对象）
 * */
public class DeppCloneTest {
    public static void main(String[] args) throws Exception {
        ConcretePrototype c1 = new ConcretePrototype();
        Person person1 = new Person("鹏城杰森");
        c1.setPerson(person1);

        //创建对象序列化输出流
        ObjectOutputStream  outputStream = new ObjectOutputStream(new FileOutputStream("a.txt"));

        //将c1对象输出到文件中
        outputStream.writeObject(c1);
        outputStream.close();

        //创建对象序列化输出流
        ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("a.txt"));

        //读取对象
        ConcretePrototype c2 = (ConcretePrototype) inputStream.readObject();
        Person person2 = c2.getPerson();
        person2.setName("峰哥亡命天涯");

        System.out.println("对象c1和c2是同一对象吗？" + (c1 == c2));
        c1.show();
        c2.show();
    }
}
