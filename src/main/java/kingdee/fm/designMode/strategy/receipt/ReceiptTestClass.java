package kingdee.fm.designMode.strategy.receipt;

import kingdee.fm.designMode.strategy.receipt.factory.ReceiptHandleStragtegyContext;
import kingdee.fm.designMode.strategy.receipt.factory.ReceiptHandleStragtegyFactory;
import kingdee.fm.designMode.strategy.receipt.object.ReceiptHandleStragtegy;

import java.util.List;

public class ReceiptTestClass {

    public static void main(String[] args) {
        List<Receipt> receiptList = ReceiptBuilder.genReceiptList();

        //获取策略上下文
        ReceiptHandleStragtegyContext context = new ReceiptHandleStragtegyContext();

        //策略模式将策略的定义、创建、使用这三个部分进行了解耦
        for (Receipt receipt:
             receiptList) {
            //获取策略设置
            ReceiptHandleStragtegyFactory.init();

            ReceiptHandleStragtegy stragtegy = ReceiptHandleStragtegyFactory.getReceiptHandleStragtegyByType(receipt.getType());

            //设置策略
            context.setReceiptHandleStragtegyContext(stragtegy);
            //执行策略
            context.handleReceipt(receipt);
        }

    }
}
