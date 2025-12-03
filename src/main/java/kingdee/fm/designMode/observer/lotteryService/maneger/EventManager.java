package kingdee.fm.designMode.observer.lotteryService.maneger;

import kingdee.fm.designMode.observer.lotteryService.subject.LotteryResult;
import kingdee.fm.designMode.observer.lotteryService.event.EventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 观察者模式：
 *
 * 优点：
 * （1）降低了目标于观察者之间的耦合关系，两者之间是抽象耦合关系；
 * （2）被观察者发送通知，所有注册的观察者都会收到信息【可实现广播机制】
 *
 * 缺点：
 * （1）如果观察者非常多，那么所有的【观察者】收到 【被观察者】发送的通知时，会产生大量的耗时
 * （2）如果【被观察者】有循环依赖的话，那么，【被观察者】 在发送通知时会使【观察者】循环调用，最终导致系统崩溃
 *
 * 使用场景：
 * （1）当一个对象状态的改变需要改变其他对象时，例如，商品库存系统中的商品数量发送变化，需要通知商品详情页、购物系统等改变商品数量；
 * （2）当一个对象发生改变时只想发送通知，而不是需要知道接收者时谁。例如：微信公众号的文章，发送者通过公众号发送，订阅者并不知道哪些用户订阅了公众号；
 * （3）需要创建一种链式触发机制。例如：在胸痛中创建一个触发链，A对象的行为将影响B对象，B对象的行为将影响C对象...这样通过观察者模式能够很好实现；
 * （4）建立基于事件触发的场景，例如JavaUI编程，鼠标点击事件、键盘监听事件；
 * （5）微博或者微信朋友圈发送的场景，例如：一个人发送了一个朋友圈，只有关注了的用户才收到消息；一旦取消关注，则无法收到消息。
 *
 *
 * */

/**
 * 事件处理类
 * */
public class EventManager {
    public enum EventType{
        MQ,Message
    }

    Map<Enum<EventType>, List<EventListener>> listeners = new HashMap<Enum<EventType>, List<EventListener>>();

    //监听器集合
    public EventManager (Enum<EventType>... operations){
        for (Enum<EventType> operation: operations) {
            this.listeners.put(operation, new ArrayList<>());
        }
    }

    /**
     * 订阅
     * @param eventType 事件类型
     * @param listener 监听
     * */
    public void subscribe(Enum<EventType> eventType, EventListener listener){
        List<EventListener> userList = listeners.get(eventType);
        userList.add(listener);
    }

    /**
     * 取消订阅
     * @param eventType 事件类型
     * @param listener 监听
     * */
    public void disSubscribe(Enum<EventType> eventType, EventListener listener){
        List<EventListener> userList = listeners.get(eventType);
        userList.remove(listener);
    }


    /**
     * 通知
     * @param eventType 事件类型
     * @param result 结果
     * */
    public void notify(Enum<EventType> eventType, LotteryResult result){
        List<EventListener> userList = listeners.get(eventType);
        for (EventListener listener:
                userList) {
            listener.doEvent(result);
        }
    }
}
