package kingdee.fm.designMode.observer.lotteryService.subject;

/**
 * 模拟摇号服务
 * */
public class DrawHouseService {

    public String lots(String uId){
        if (uId.hashCode() % 2 == 0){
            return "恭喜ID为：" + uId + "的用户，在本次摇号中中签！！！";
        }else{
            return "很遗憾，ID为：" + uId + "的用户，在本次摇号中未能中签！！！";
        }
    }
}
