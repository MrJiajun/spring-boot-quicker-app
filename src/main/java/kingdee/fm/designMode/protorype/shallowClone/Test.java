package kingdee.fm.designMode.protorype.shallowClone;

public class Test {
    public static void main(String[] args) throws Exception {
        ConcretePrototype c1 = new ConcretePrototype();
        ConcretePrototype c2 = c1.clone();

        System.out.println("对象c1和c2是同一对象吗？" + (c1 == c2));
    }
}
