package kingdee.fm.observer.lotteryService;

import kingdee.fm.observer.lotteryService.service.LotteryService;
import kingdee.fm.observer.lotteryService.service.LotteryServiceImpl;
import kingdee.fm.observer.lotteryService.subject.LotteryResult;

public class LotteryTest {

    public static void main(String[] args) {

        LotteryService lotteryService = new LotteryServiceImpl();

        LotteryResult result = lotteryService.lotteryAndMsg("3496940226");

        System.out.println(result);
    }
}
