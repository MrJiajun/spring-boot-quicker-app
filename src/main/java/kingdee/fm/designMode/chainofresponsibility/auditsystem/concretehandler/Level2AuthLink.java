package kingdee.fm.designMode.chainofresponsibility.auditsystem.concretehandler;

import kingdee.fm.designMode.chainofresponsibility.auditsystem.handler.AuthLink;
import kingdee.fm.designMode.chainofresponsibility.auditsystem.info.AuditInfo;
import kingdee.fm.designMode.chainofresponsibility.auditsystem.info.AuthService;

import java.text.ParseException;
import java.util.Date;


public class Level2AuthLink extends AuthLink {

    private Date beginDate = dateFormat.parse("2025-01-01 10:00:00");
    private Date endDate = dateFormat.parse("2025-01-31 10:00:00");


    public Level2AuthLink(String levelUserID, String levelUserName) throws ParseException {
        super(levelUserID, levelUserName);
    }

    @Override
    public AuditInfo doAuth(String levelUserID, String billID, Date auditDate) {

        Date date = AuthService.getAuthInfo(levelUserID, billID);

        if(date == null){
            return new AuditInfo("0001", "单据号：", billID, "审批状态：待二级审批负责人处理", levelUserName);
        }

        AuthLink nextAuthLink = super.getNextLink();

        if(nextAuthLink == null){
            return new AuditInfo("0000", "单据号：", billID, "审批状态：二级审批已完成", "时间", dateFormat.format(date), levelUserName);
        }

        if(auditDate.before(beginDate) || auditDate.after(endDate)){
            return new AuditInfo("0000", "单据号：", billID, "审批状态：二级审批已完成", "时间", dateFormat.format(date), levelUserName);
        }

        return nextAuthLink.doAuth(levelUserID, billID, auditDate);
    }
}
