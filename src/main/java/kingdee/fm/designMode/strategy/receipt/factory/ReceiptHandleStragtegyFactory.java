package kingdee.fm.designMode.strategy.receipt.factory;

import kingdee.fm.designMode.strategy.receipt.impls.Mt1011ReceiptHandleStragtegy;
import kingdee.fm.designMode.strategy.receipt.impls.Mt2101ReceiptHandleStragtegy;
import kingdee.fm.designMode.strategy.receipt.object.ReceiptHandleStragtegy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReceiptHandleStragtegyFactory {

    public ReceiptHandleStragtegyFactory(){

    }

    private static Map<String , ReceiptHandleStragtegy> stragtegyMap;

    public static void init(){

        //这里可以使用反射来处理
        stragtegyMap = new HashMap<String , ReceiptHandleStragtegy> ();

        stragtegyMap.put("MT1011", new Mt1011ReceiptHandleStragtegy());
        stragtegyMap.put("MT2101", new Mt2101ReceiptHandleStragtegy());
    }

    //根据回执类型来获取回执处理类
    public static ReceiptHandleStragtegy getReceiptHandleStragtegyByType(String type){
        return stragtegyMap.get(type);
    }
}
