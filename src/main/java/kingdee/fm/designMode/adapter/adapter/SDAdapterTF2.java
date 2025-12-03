package kingdee.fm.designMode.adapter.adapter;

import kingdee.fm.designMode.adapter.adaptee.TFCardImpl;
import kingdee.fm.designMode.adapter.target.SDCard;
import kingdee.fm.designMode.adapter.target.TFCard;

public class SDAdapterTF2 implements SDCard {

    private TFCard tfCard;

    public SDAdapterTF2(TFCard tfCard){
        this.tfCard = tfCard;
    }

    @Override
    public String readSD() {
        System.out.println("adapter read tf card...");
        return tfCard.readTF();
    }

    @Override
    public void writeToSD(String data) {
        System.out.println("adapter write tf card...");
        tfCard.writeToTF(data);
    }
}
