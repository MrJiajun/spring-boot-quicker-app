package kingdee.fm.designMode.observer.lotteryService.event;

import kingdee.fm.designMode.observer.lotteryService.subject.LotteryResult;

public class MessageEventListener implements EventListener {

    @Override
    public void doEvent(LotteryResult result) {
        System.out.println("发送短信通知用户ID为：" + result.getuId() + "，您的摇号结果如下：" + result.getMsg());
    }
}
