package kingdee.fm.designMode.command;

import java.util.HashMap;
import java.util.Map;

public class Order {

    private int tableNum;

    private Map<String, Integer> foodMenu = new HashMap<String, Integer>();


    public int getTableNum() {
        return tableNum;
    }

    public void setTableNum(int tableNum) {
        this.tableNum = tableNum;
    }

    public Map<String, Integer> getFoodMenu() {
        return foodMenu;
    }

    public void setFoodMenu(Map<String, Integer> foodMenu) {
        this.foodMenu = foodMenu;
    }
}
