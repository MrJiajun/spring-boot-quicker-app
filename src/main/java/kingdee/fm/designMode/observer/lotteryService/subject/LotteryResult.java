package kingdee.fm.designMode.observer.lotteryService.subject;

import java.util.Date;

public class LotteryResult {

    private String uId;

    private String msg;

    private Date dataTime;

    public LotteryResult(String uId, String msg, Date dataTime){
        this.uId = uId;
        this.msg = msg;
        this.dataTime = dataTime;
    }

    public String getuId() {
        return uId;
    }

    public void setuId(String uId) {
        this.uId = uId;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Date getDataTime() {
        return dataTime;
    }

    public void setDataTime(Date dataTime) {
        this.dataTime = dataTime;
    }
}
