package kingdee.fm.adapter.adapter;

import kingdee.fm.adapter.adaptee.TFCardImpl;
import kingdee.fm.adapter.target.SDCard;

public class SDAdapterTF extends TFCardImpl implements SDCard {
    @Override
    public String readSD() {
        System.out.println("adapter read tf card...");
        return readTF();
    }

    @Override
    public void writeToSD(String data) {
        System.out.println("adapter write tf card...");
        writeToTF(data);
    }
}
