package kingdee.fm.designMode.observer.lotteryService;

import kingdee.fm.designMode.observer.lotteryService.service.LotteryService;
import kingdee.fm.designMode.observer.lotteryService.service.LotteryServiceImpl;
import kingdee.fm.designMode.observer.lotteryService.subject.LotteryResult;

public class LotteryTest {

    public static void main(String[] args) {

        LotteryService lotteryService = new LotteryServiceImpl();

        LotteryResult result = lotteryService.lotteryAndMsg("3496940226");

        System.out.println(result);
    }
}
