package kingdee.fm.designMode.composite;

import kingdee.fm.designMode.composite.leaf.Directory;
import kingdee.fm.designMode.composite.leaf.File;

public class TestClient {

    public static void main(String[] args) {
        //根节点
        Directory rootDir = new Directory("root");

        //树节点
        Directory leafDir = new Directory("leaf");

        //向leaf目录中添加叶子节点
        leafDir.add(new File("vi", 10000));
        leafDir.add(new File("test", 20000));

        Directory tmpDir = new Directory("tmp");

        Directory usrDir = new Directory("usr");

        Directory mysqlDir = new Directory("mysql");
        usrDir.add(new File("my.cnf", 60));
        mysqlDir.add(new File("test.db", 26000));

        usrDir.add(mysqlDir);

        rootDir.add(leafDir);
        rootDir.add(tmpDir);
        rootDir.add(mysqlDir);

        rootDir.printList("");
    }

}
