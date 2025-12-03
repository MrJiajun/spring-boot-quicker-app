package kingdee.fm.chainofresponsibility.demo.concretehandler;

import kingdee.fm.chainofresponsibility.demo.client.RequestData;
import kingdee.fm.chainofresponsibility.demo.handler.RequestHandler;

public class RequestHandlerImplsA extends RequestHandler {
    @Override
    public void handle(RequestData data) {
        System.out.println("执行RequestHandlerImplsA的代码逻辑，处理：" + data.getBytes());

        data.setBytes(data.getBytes().replace("A", ""));

        if(successor != null){
            successor.handle(data);
        } else {
            System.out.println("执行终止！");
        }

    }
}
