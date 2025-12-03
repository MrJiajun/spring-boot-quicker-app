package kingdee.fm.designMode.visitor;

import java.math.BigDecimal;
import java.util.Date;

public class Candy extends Product implements Acceptable{



    public Candy(String name, Date productDate, BigDecimal price) {
        super(name, productDate, price);
    }

    @Override
    public void accept(Visitor visitor) {
        //accept实现方法中调用访问者并将自己this传回。this是一个明确的身份，不存在任何泛型
        visitor.visit(this);
    }
}
