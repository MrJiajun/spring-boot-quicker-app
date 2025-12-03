package kingdee.fm.designMode.composite.leaf;

public abstract class Entry {

    //获取文件名
    public abstract String getName();

    //获取文件大小
    public abstract int getSize();

    //添加文件夹或者文件
    public abstract Entry add(Entry entry);

    public abstract void printList(String perfix);

    public String toString(){
        return getName() + "(" + getSize() + ")";
    }
}
