package kingdee.fm.designMode.composite.component;

public abstract class Component {
    //增加成员
    public abstract void add(Component componet);
    //删除成员
    public abstract void remove(Component componet);
    //获取子节点成员
    public abstract Component getChild(int i);
    //业务方法
    public abstract void operation();
}
