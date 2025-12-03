package kingdee.fm.designMode.observer.lotteryService.event;

import kingdee.fm.designMode.observer.lotteryService.subject.LotteryResult;

public class MQEventListener implements EventListener {

    @Override
    public void doEvent(LotteryResult result) {
        System.out.println("记录用户摇号结果（MQ），用户ID" + result.getuId() + "，摇号结果是：" + result.getMsg());
    }
}
