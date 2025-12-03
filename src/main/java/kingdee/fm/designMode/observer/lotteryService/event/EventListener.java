package kingdee.fm.designMode.observer.lotteryService.event;

import kingdee.fm.designMode.observer.lotteryService.subject.LotteryResult;

public interface EventListener {

    public void doEvent(LotteryResult result);

}
