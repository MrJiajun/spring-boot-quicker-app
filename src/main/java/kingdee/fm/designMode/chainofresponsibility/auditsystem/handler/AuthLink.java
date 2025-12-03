package kingdee.fm.designMode.chainofresponsibility.auditsystem.handler;

import kingdee.fm.designMode.chainofresponsibility.auditsystem.info.AuditInfo;

import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class AuthLink {

    protected SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    protected String levelUserID;

    protected String levelUserName;

    protected AuthLink nextLink;

    public AuthLink(String levelUserID, String levelUserName){

        this.levelUserID = levelUserID;

        this.levelUserName = levelUserName;
    }

    public AuthLink getNextLink(){
        return nextLink;
    }

    public AuthLink appendNext(AuthLink next){
        this.nextLink = next;
        return this;
    }

    public abstract AuditInfo doAuth(String levelUserID, String levelUserName, Date auditDate);

}
