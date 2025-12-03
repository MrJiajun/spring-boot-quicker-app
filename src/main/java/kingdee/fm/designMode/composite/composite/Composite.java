package kingdee.fm.designMode.composite.composite;

import kingdee.fm.designMode.composite.component.Component;

import java.util.ArrayList;

/**
 *
 * 组合模式的分类：
 * 一、透明组合模式：
 * 抽象跟节点角色中声明了所有用于管理成员对象的方法，比如再示例component声明了add、remove、getChild方法，
 * 这样做的好吃就是确保所有的构件类都有相同的接口。透明组合模式也是组合模式的标准形式。
 *
 * 透明组合模式的缺点是不够安全，因为叶子对象和容器对象子在本质上是有区别的，叶子对象不可能有下一个层次的对象，即不可能包含成员对象，因此为其提供
 * add()、remove()等方法是没有意义的，这在编码阶段不会出错，但是在运行阶段如果调用这些方法可能会出错（如果没有提供相应的错误处理代码）
 *
 * 二、安全组合模式
 * 在抽象构建角色中没有声明任何用于成员对象的方法，而是在树枝节点类中声明并实现这些方法。安全组合模式中缺点是不够透明，因为叶子节点构件和容器构件具有不同的方法，
 * 且容器构件中那些用于管理成员对象的方法没有在抽象构件类中定义，因此客户端不能完全针对抽象编程，必须有区别地对待叶子构件和容器构件。
 *
 *
 * 三、组合模式的优点：
 * （1）组合模式可以清楚地定义分层次的复杂对象，对象的全部或者部分层次，它让客户端忽略了层次的差异，方便对整个层次结构进行控制；
 * （2）客户端可以一致地使用一个组合结构或其中单个对象，不必关心处理的是单个对象还是整个组合结构，简化了客户端代码；
 * （3）在组合模式中，增加新的树枝节点和叶子节点都很方便，无序对现有类库进行任何修改，符合“开闭原则”；
 * （4）组合模式为树形结构的面向对象实现体提供了一种灵活的解决方案，通过叶子节点和树枝节点的递归组合，可以形成复杂的树形结构，但是对树形结构的控制却非常简单。
 *
 *
 * 四、组合模式的缺点
 * 使用组合模式的前提在于，你的业务场景必须能够形成数形结构，所以，组合模式的应用场景比较局限，它并不是一种很常用的设计模式
 *
 * 使用场景如下：
 * （1）处理一个树形结构，例如人员组织架构调整、订单信息；
 * （2）跨越多个层次结构聚合数据，例如统计文件夹下的文件总数；
 * （3）统一处理一个构件中的多个对象，例如遍历文件夹下所有xml类型的文件内容。
 * */
public class Composite extends Component {

    private ArrayList<Component> list = new ArrayList<>();

    public void add(Component component){
        list.add(component);
    }

    public void remove(Component component){
        list.remove(component);
    }

    @Override
    public Component getChild(int i) {
        return (Component) list.get(i);
    }

    @Override
    public void operation() {
        for (int i = 0; i < list.size(); i++) {
            Component component = list.get(i);
            component.operation();
        }
    }
}
