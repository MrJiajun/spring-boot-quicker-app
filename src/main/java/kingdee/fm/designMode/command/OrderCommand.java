package kingdee.fm.designMode.command;

import java.util.Set;

public class OrderCommand implements Command{

    private Chef receiver;

    private Order order;

    public OrderCommand(Chef receiver, Order order){
        this.receiver = receiver;
        this.order = order;
    }

    @Override
    public void execute() {
        System.out.println(order.getTableNum() + "桌的订单：");

        Set<String> keys = order.getFoodMenu().keySet();
        for(String key :keys){
            receiver.makeFood(order.getFoodMenu().get(key), key);
        }
        try{
            Thread.sleep(1000);
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println(order.getTableNum() + "桌的菜已经上齐。");
    }
}
