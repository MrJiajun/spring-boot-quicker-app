package kingdee.fm.designMode.bridge.concreteImplementor;

import kingdee.fm.designMode.bridge.abstraction.IPayMode;

public class PayFingerPrintMode implements IPayMode {
    @Override
    public boolean security(String uuId) {

        System.out.println("指纹支付，风控校验-----提取指纹信息！");
        return true;
    }
}
