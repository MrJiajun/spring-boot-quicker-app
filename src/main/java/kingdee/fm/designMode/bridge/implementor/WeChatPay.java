package kingdee.fm.designMode.bridge.implementor;

import kingdee.fm.designMode.bridge.abstraction.IPayMode;
import kingdee.fm.designMode.bridge.refinedAbstraction.Pay;

import java.math.BigDecimal;

public class WeChatPay extends Pay {


    public WeChatPay(IPayMode iPayMode) {
        super(iPayMode);
    }

    @Override
    public String transfer(String uuId, String traceId, BigDecimal amount) {

        System.out.println("微信渠道支付转账开始...");

        boolean security = iPayMode.security(uuId);

        System.out.println("微信渠道支付风控校验：" + uuId + ", traceID：" + traceId + ", isSafe：" + security);

        if(!security){
            System.out.println("微信渠道支付转账失败！");
            return "500";
        }else{
            System.out.println("微信渠道支付转账成功，转账金额为："+ amount +"！");
            return "200";
        }
    }
}
