package kingdee.fm.observer.lotteryService.event;

import kingdee.fm.observer.lotteryService.subject.LotteryResult;

public interface EventListener {

    public void doEvent(LotteryResult result);

}
