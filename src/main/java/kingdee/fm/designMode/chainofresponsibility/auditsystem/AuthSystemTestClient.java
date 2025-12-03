package kingdee.fm.designMode.chainofresponsibility.auditsystem;

import kingdee.fm.designMode.chainofresponsibility.auditsystem.concretehandler.Level2AuthLink;
import kingdee.fm.designMode.chainofresponsibility.auditsystem.concretehandler.Level3AuthLink;
import kingdee.fm.designMode.chainofresponsibility.auditsystem.handler.AuthLink;
import kingdee.fm.designMode.chainofresponsibility.auditsystem.info.AuthService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AuthSystemTestClient {


    public static void main(String[] args) throws ParseException {
        AuthLink authLink = new Level3AuthLink("00000040226", "wang")
                .appendNext(new Level2AuthLink("00000034969", "deng"))
                .appendNext(new Level2AuthLink("00000000001", "robot"));

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentDate = format.parse("2024-11-02 00:00:00");

        authLink.doAuth("研发牛马", "13428755345830485", currentDate);

        AuthService.audit("00000040226", "13428755345830485");
        authLink.doAuth("研发牛马", "13428755345830485", currentDate);

        AuthService.audit("00000034969", "13428755345830485");
        authLink.doAuth("研发牛马", "13428755345830485", currentDate);

        AuthService.audit("00000000001", "13428755345830485");
        authLink.doAuth("研发牛马", "13428755345830485", currentDate);
    }
}
