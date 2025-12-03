package kingdee.fm.designMode.memento.demo;

public class ClientTest {


    public static void main(String[] args) {
        //创建发起人对象
        System.out.println("创建发起人对象");
        Originator originator = new Originator();
        originator.setId("123456");
        originator.setName("spike");
        originator.setPhone("41234297534");
        System.out.println("==================" + originator);

        //创建负责人对象，并保存备忘录对象
        Caretaker caretaker = new Caretaker();
        caretaker.setMemento(originator.Create());

        //修改
        System.out.println("修改");
        originator.setName("update");
        System.out.println("==================" + originator);

        //从负责人对象中获取备忘录对象，实现撤销
        originator.restore(caretaker.getMemento());
        System.out.println("从负责人对象中获取备忘录对象，实现撤销");
        System.out.println("==================" + originator);
    }
}
