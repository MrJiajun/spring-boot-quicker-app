package kingdee.fm.strategy.receipt.impls;

import kingdee.fm.strategy.receipt.Receipt;
import kingdee.fm.strategy.receipt.object.ReceiptHandleStragtegy;

public class Mt2101ReceiptHandleStragtegy implements ReceiptHandleStragtegy {
    @Override
    public void handleReceipt(Receipt receipt) {
        System.out.println("解析报文MT2101：" + receipt.getMsg());
    }
}
