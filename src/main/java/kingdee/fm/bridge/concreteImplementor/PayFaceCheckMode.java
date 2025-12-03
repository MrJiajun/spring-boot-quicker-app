package kingdee.fm.bridge.concreteImplementor;

import kingdee.fm.bridge.abstraction.IPayMode;

public class PayFaceCheckMode implements IPayMode {
    @Override
    public boolean security(String uuId) {

        System.out.println("人脸识别支付，风控校验-----提取人脸面部信息！");
        return true;
    }
}
