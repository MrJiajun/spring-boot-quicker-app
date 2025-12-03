package kingdee.fm.designMode.strategy.receipt;

public class Receipt {

    //回执信息
    private String msg;

    //回执类型
    private String type;

    public Receipt(String msg, String type){
        this.msg = msg;
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
