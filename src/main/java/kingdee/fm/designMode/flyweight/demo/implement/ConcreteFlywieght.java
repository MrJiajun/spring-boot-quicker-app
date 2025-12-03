package kingdee.fm.designMode.flyweight.demo.implement;

import kingdee.fm.designMode.flyweight.demo.abstracts.Flyweight;

public class ConcreteFlywieght extends Flyweight {

    private String intrinsicstate;

    public ConcreteFlywieght(String intrinsicstate){
        this.intrinsicstate = intrinsicstate;
    }

    @Override
    public void operation(String extrinsicstate) {
        System.out.println("====共享的享元对象， 内部状态：" + intrinsicstate + ", 外部状态：" + extrinsicstate);
    }
}
