package kingdee.fm.chainofresponsibility.demo.concretehandler;

import kingdee.fm.chainofresponsibility.demo.client.RequestData;
import kingdee.fm.chainofresponsibility.demo.handler.RequestHandler;

public class RequestHandlerImplsB extends RequestHandler {
    @Override
    public void handle(RequestData data) {
        System.out.println("执行RequestHandlerImplsB的代码逻辑，处理：" + data.getBytes());

        data.setBytes(data.getBytes().replace("B", ""));

        if(successor != null){
            successor.handle(data);
        } else {
            System.out.println("执行终止！");
        }

    }
}
