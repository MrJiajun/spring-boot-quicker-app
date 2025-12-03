package kingdee.fm.chainofresponsibility.demo.handler;

import kingdee.fm.chainofresponsibility.demo.client.RequestData;

public abstract class RequestHandler {

    protected RequestHandler successor = null;

    public void setSuccessor(RequestHandler successor){
        this.successor = successor;
    }

    public abstract void handle(RequestData data);
}
