package kingdee.fm.designMode.adapter.adapter;

import kingdee.fm.designMode.adapter.adaptee.TFCardImpl;
import kingdee.fm.designMode.adapter.target.SDCard;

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
