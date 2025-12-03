package kingdee.fm.adapter;

import kingdee.fm.adapter.adaptee.SDCardImpl;
import kingdee.fm.adapter.adaptee.TFCardImpl;
import kingdee.fm.adapter.adapter.SDAdapterTF;
import kingdee.fm.adapter.adapter.SDAdapterTF2;
import kingdee.fm.adapter.target.SDCard;
import kingdee.fm.adapter.target.TFCard;

public class AdapterTest2 {
    public static void main(String[] args) {
        Computer computer = new Computer();
        SDCard sdCard = new SDCardImpl();
        System.out.println(computer.Read(sdCard));


        System.out.println("---------------------------");
        TFCard tfCard = new TFCardImpl();
        SDAdapterTF2 sdAdapterTF = new SDAdapterTF2(tfCard);
        System.out.println(computer.Read(sdAdapterTF));
    }
}
