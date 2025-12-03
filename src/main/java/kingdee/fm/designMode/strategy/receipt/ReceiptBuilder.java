package kingdee.fm.designMode.strategy.receipt;

import java.util.ArrayList;
import java.util.List;

public class ReceiptBuilder {

    public static List<Receipt> genReceiptList(){
        List<Receipt> list = new ArrayList<Receipt>();
        list.add(new Receipt("MT1101回执信息！", "MT1101"));
        list.add(new Receipt("MT1011回执信息！", "MT1011"));
        list.add(new Receipt("MT2101回执信息！", "MT2101"));
        list.add(new Receipt("MT3101回执信息！", "MT3101"));
        return list;
    }
}
