package kingdee.fm.facade;

import kingdee.fm.facade.facade.SmartApplicationFacade;

public class FacadeTest {
    public static void main(String[] args) {
        SmartApplicationFacade facade = new SmartApplicationFacade();
        facade.controller("打开电器");
        facade.controller("关闭电器");
        facade.controller(null);
    }
}
