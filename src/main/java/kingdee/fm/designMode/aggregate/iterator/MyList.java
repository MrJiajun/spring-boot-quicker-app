package kingdee.fm.designMode.aggregate.iterator;


/**
 * 在软件系统中，容器对象拥有两个职责：（1）存储数据；（2）遍历数据。从依赖性上看，前者是聚合对象的基本职责，而后者是可变化的又是可分离的。
 * 因此，可以将遍历数据的行为从容器中共抽取处理啊，封装到迭代器对象中，由迭代器来提供遍历数据的行为。这将简化聚合对象的设计，更加符合单一职责原则。
 * */

public interface MyList<T> {

    //获取迭代器对象的抽象方法（面向接口编程）
    MyIterator<T> Iterator();

}
