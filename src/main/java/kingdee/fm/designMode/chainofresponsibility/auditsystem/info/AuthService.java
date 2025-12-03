package kingdee.fm.designMode.chainofresponsibility.auditsystem.info;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private static Map<String, Date> authMap = new HashMap<String, Date>();

    public static void audit(String id, String billId){
        System.out.println("进入审批流程，审批人ID：" + id);
        authMap.put(id.concat(billId), new Date());
    }

    public static Date getAuthInfo(String id, String billId){
        //key = 审批人ID + 单据ID
        return authMap.get(id.concat(billId));
    }
}
