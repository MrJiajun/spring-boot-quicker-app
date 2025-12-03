package kingdee.fm.designMode.template.demo;

public class TestTemplate {

    public static void main(String[] args) {
        AbstractClassTemplate A = new ConcreteClassA();
        A.run("");

        System.out.println("----------------------------分割线---------------------------------");

        AbstractClassTemplate B = new ConcreteClassB();
        B.run("x");
    }
}
