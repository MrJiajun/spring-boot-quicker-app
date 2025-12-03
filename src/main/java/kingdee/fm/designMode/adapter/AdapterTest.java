package kingdee.fm.designMode.adapter;

import kingdee.fm.designMode.adapter.adaptee.SDCardImpl;
import kingdee.fm.designMode.adapter.adaptee.TFCardImpl;
import kingdee.fm.designMode.adapter.adapter.SDAdapterTF;
import kingdee.fm.designMode.adapter.target.SDCard;
import kingdee.fm.designMode.adapter.target.TFCard;

public class AdapterTest {
    public static void main(String[] args) {
        Computer computer = new Computer();
        SDCard sdCard = new SDCardImpl();
        System.out.println(computer.Read(sdCard));


        System.out.println("---------------------------");
        TFCard tfCard = new TFCardImpl();
        SDAdapterTF sdAdapterTF = new SDAdapterTF();
        System.out.println(computer.Read(sdAdapterTF));
    }
}
