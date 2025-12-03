package kingdee.fm.designMode.visitor;


import java.math.BigDecimal;
import java.util.Date;

public class DisCountVisitor implements Visitor{

    private Date billDate;

    public DisCountVisitor(Date billDate){
        this.billDate = billDate;
        System.out.println("结算日期为: " + billDate);
    }


    @Override
    public void visit(Candy candy) {
        System.out.println("糖果：" + candy.getName());

        long days = billDate.getDay() - candy.getProductDate().getDay();

        if(days > 180){
            System.out.println("超过半年的糖果，请勿食用！");

        }else {
            BigDecimal rate = new BigDecimal(0.9);
            BigDecimal discountPrice = candy.getPrice().multiply(rate);

            System.out.println("糖果打折后的价格：" + discountPrice);
        }

    }

    @Override
    public void visit(Wine wine) {
        System.out.println("酒类:"+ wine.getName() + "，没有价格折扣，原价：" + wine.getPrice());
    }

    @Override
    public void visit(Fruit fruit) {
        System.out.println("水果：" + fruit.getName());

        long days = billDate.getDay() - fruit.getProductDate().getDay();
        BigDecimal rate;
        if(days > 7){
            System.out.println("超过7天的水果，请勿食用！");
            return;
        } else if(days >3){
            rate = new BigDecimal(0.5);
        } else {
            rate = new BigDecimal(1);
        }

        BigDecimal discountPrice = fruit.getPrice().multiply(rate);

        System.out.println("水果的价格：" + discountPrice);
    }
}
