package kingdee.fm.designMode.composite.leaf;

import java.util.ArrayList;

public class Directory extends Entry{

    private String name;

    private ArrayList<Entry> directoryList = new ArrayList<>();

    public Directory(String name){
        this.name = name;
    }


    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getSize() {
        return 0;
    }

    @Override
    public Entry add(Entry entry) {
        directoryList.add(entry);
        return this;
    }

    @Override
    public void printList(String perfix) {
        System.out.println("/" + this);
        for (Entry entry: directoryList) {
            entry.printList("/" + name);
        }
    }
}
