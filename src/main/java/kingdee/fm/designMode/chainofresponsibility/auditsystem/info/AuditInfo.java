package kingdee.fm.designMode.chainofresponsibility.auditsystem.info;

public class AuditInfo {

    private String code;

    private String info = "";


    public AuditInfo(String code, String... infos){
        this.code = code;
        for (int i = 0; i < infos.length; i++) {
            String info = infos[i];
            if(i != infos.length - 1){
                this.info = this.info.concat( info + ", ");
            }else{
                this.info = this.info.concat( info + "。 ");
            }
        }
    }

    public String toString(){
        return "[AuditInfo { code:" + code + " '\' , info = " + info + " '\' }";
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
}
