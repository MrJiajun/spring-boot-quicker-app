package kingdee.fm.adapter.adaptee;

import kingdee.fm.adapter.target.TFCard;

public class TFCardImpl implements TFCard {

    @Override
    public String readTF() {
        return "tf card reading data...";
    }

    @Override
    public void writeToTF(String data) {
        System.out.println("tf card write data:" + data);
    }
}
