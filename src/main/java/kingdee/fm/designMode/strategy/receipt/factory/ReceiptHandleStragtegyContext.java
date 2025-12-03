package kingdee.fm.designMode.strategy.receipt.factory;

import kingdee.fm.designMode.strategy.receipt.Receipt;
import kingdee.fm.designMode.strategy.receipt.object.ReceiptHandleStragtegy;

public class ReceiptHandleStragtegyContext {

    private ReceiptHandleStragtegy receiptHandleStragtegy;

    public void setReceiptHandleStragtegyContext(ReceiptHandleStragtegy receiptHandleStragtegy){
        this.receiptHandleStragtegy = receiptHandleStragtegy;
    }

    public void handleReceipt(Receipt receipt){
        if(receipt != null && receiptHandleStragtegy != null){
            this.receiptHandleStragtegy.handleReceipt(receipt);
        }

    }

}
