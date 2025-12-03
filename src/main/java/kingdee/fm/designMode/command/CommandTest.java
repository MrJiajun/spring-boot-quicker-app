package kingdee.fm.designMode.command;

public class CommandTest {

    public static void main(String[] args) {
        Order order1 = new Order();
        order1.setTableNum(1);
        order1.getFoodMenu().put("佛跳墙", 1);
        order1.getFoodMenu().put("茅台迎宾", 2);


        Order order2 = new Order();
        order2.setTableNum(3);
        order2.getFoodMenu().put("满汉全席", 1);
        order2.getFoodMenu().put("古井贡酒", 2);

        //创建接收者
        Chef receiver = new Chef();

        //将订单和接受者封装成命令对象
        OrderCommand command1 = new OrderCommand(receiver, order1);
        OrderCommand command2 = new OrderCommand(receiver, order2);

        //创建调用者
        Waiter waiter = new Waiter();
        waiter.setCommands(command1);
        waiter.setCommands(command1);

        //将订单发送到后厨
        waiter.orderUp();
    }


}
