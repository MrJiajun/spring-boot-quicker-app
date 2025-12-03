package kingdee.fm.designMode.template.demo;

public class ConcreteClassB extends AbstractClassTemplate{
    @Override
    public void step3(String key) {
        System.out.println("在子类B中---->执行步骤3");
    }

    @Override
    public void step4(String key) {
        System.out.println("在子类B中---->执行步骤4");
    }
}
