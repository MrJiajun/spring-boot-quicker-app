package kingdee.fm.designMode.memento.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


/**
 * Memento 代表玩家状态
 * @author spikeCong
 * @date 2025/03/14
 * */
public class Memento {

    //所持金钱
    private BigDecimal amount;

    //获得的水果
    private ArrayList fruits;


    public Memento(BigDecimal amount){
        this.amount = amount;
        this.fruits = new ArrayList();
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public List getFruits() {
        return (List) fruits.clone();
    }

    public void addFruits(String fruit) {
        this.fruits.add(fruit);
    }
}
