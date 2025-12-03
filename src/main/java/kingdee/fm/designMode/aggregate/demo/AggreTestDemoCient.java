package kingdee.fm.designMode.aggregate.demo;

import java.util.ArrayList;

public class AggreTestDemoCient {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("muyi");
        list.add("chengyunqing");
        list.add("jiangyu");
        list.add("jianglei");
        list.add("shihu");
        list.add("xueyue");
        list.add("yingmengfei");

        Iterator<String> iterator = new ConcreteIterator(list);
        while (iterator.hasNext()){
            System.out.println(iterator.getCurrentElement());
            iterator.next();
        }

        System.out.println("=========使用ArrayList集合中的iterator()方法获取迭代器将创建迭代器的方法放入集合容器中，这样做的好处是对客户端封装了迭代器的实现细节========");


        java.util.Iterator<String> it = list.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
            iterator.next();
        }

    }



}
