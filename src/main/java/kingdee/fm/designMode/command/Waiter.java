package kingdee.fm.designMode.command;


import java.util.ArrayList;

public class Waiter {

    private ArrayList<Command> commands;

    public Waiter(){
        commands = new ArrayList<>();
    }

    public Waiter(ArrayList<Command> commands){
        this.commands = commands;
    }

    public void setCommands(Command command){
        commands.add(command);
    }

    public void orderUp(){
        System.out.println("服务员：您有新的饿了么订单，请及时处理......");
        for (Command cd: commands
             ) {
            if(cd != null){
                cd.execute();
            }
        }
    }
}
