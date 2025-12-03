package kingdee.fm.designMode.bridge.concreteImplementor;

import kingdee.fm.designMode.bridge.abstraction.IPayMode;

public class PayPassWordCheckMode implements IPayMode {
    @Override
    public boolean security(String uuId) {

        System.out.println("密码支付，风控校验-----支付环境安全！");
        return true;
    }
}
