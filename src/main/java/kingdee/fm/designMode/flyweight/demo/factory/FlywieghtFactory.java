package kingdee.fm.designMode.flyweight.demo.factory;

import kingdee.fm.designMode.flyweight.demo.abstracts.Flyweight;
import kingdee.fm.designMode.flyweight.demo.implement.ConcreteFlywieght;

import java.util.HashMap;
import java.util.Map;

public class FlywieghtFactory {

    private Map<String, Flyweight> pool = new HashMap<>();

    public FlywieghtFactory(){
        pool.put("A", new ConcreteFlywieght("A"));
        pool.put("B", new ConcreteFlywieght("B"));
        pool.put("C", new ConcreteFlywieght("C"));
    }

    public Flyweight getFlyweight(String key){
        if(pool.containsKey(key)){
            System.out.println("====享元池中存在，直接复用，key:" + key);
            return pool.get(key);
        } else {
            System.out.println("====享元池中不存在，创建并复用，key:" + key);
            Flyweight fw = new ConcreteFlywieght(key);
            pool.put(key, fw);
            return fw;
        }
    }

}
