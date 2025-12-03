package kingdee.fm.designMode.bridge.refinedAbstraction;

import kingdee.fm.designMode.bridge.abstraction.IPayMode;

import java.math.BigDecimal;

public abstract class Pay {

    //桥接对象
    protected IPayMode iPayMode;

    public Pay(IPayMode iPayMode){
        this.iPayMode = iPayMode;
    }

    public abstract String transfer(String uuId, String traceId, BigDecimal amount);
}
