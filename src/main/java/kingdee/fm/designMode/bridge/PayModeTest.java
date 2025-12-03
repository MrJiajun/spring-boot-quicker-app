package kingdee.fm.designMode.bridge;

import kingdee.fm.designMode.bridge.concreteImplementor.PayFaceCheckMode;
import kingdee.fm.designMode.bridge.concreteImplementor.PayFingerPrintMode;
import kingdee.fm.designMode.bridge.implementor.AliPay;
import kingdee.fm.designMode.bridge.implementor.WeChatPay;
import kingdee.fm.designMode.bridge.refinedAbstraction.Pay;

import java.math.BigDecimal;

public class PayModeTest {
    public static void main(String[] args) {
        System.out.println("测试场景：微信支付，人脸识别付款");
        Pay wxPay = new WeChatPay(new PayFaceCheckMode());
        wxPay.transfer("wx_234123435", "djj_2342342345", new BigDecimal(500));

        System.out.println();
        System.out.println("----------------------------------------------------------------");
        System.out.println();

        System.out.println("测试场景：支付宝支付，指纹付款");
        Pay aliPay = new AliPay(new PayFingerPrintMode());
        aliPay.transfer("wx_234123435", "djj_2342342345", new BigDecimal(520));
    }
}
