package kingdee.fm.chainofresponsibility.demo;

import kingdee.fm.chainofresponsibility.demo.client.RequestData;
import kingdee.fm.chainofresponsibility.demo.concretehandler.RequestHandlerImplsA;
import kingdee.fm.chainofresponsibility.demo.concretehandler.RequestHandlerImplsB;
import kingdee.fm.chainofresponsibility.demo.concretehandler.RequestHandlerImplsC;
import kingdee.fm.chainofresponsibility.demo.handler.RequestHandler;

public class TestClientClass {

    public static void main(String[] args) {
        RequestHandler handlerA = new RequestHandlerImplsA();
        RequestHandler handlerB = new RequestHandlerImplsB();
        RequestHandler handlerC = new RequestHandlerImplsC();

        handlerA.setSuccessor(handlerB);
        handlerB.setSuccessor(handlerC);

        RequestData requestData = new RequestData("发送请求数据：ABCDEFG");

        handlerA.handle(requestData);
    }
}
