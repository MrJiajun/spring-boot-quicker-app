package kingdee.fm.designMode.composite.leaf;

public class File extends Entry{

    private String name;

    private int age;

    public File(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return age;
    }

    @Override
    public Entry add(Entry entry) {
        return null;
    }

    @Override
    public void printList(String perfix) {
        System.out.println(perfix + "/" + this);
    }
}
