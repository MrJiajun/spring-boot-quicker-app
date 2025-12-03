package kingdee.fm.adapter.adaptee;

import kingdee.fm.adapter.target.SDCard;

public class SDCardImpl implements SDCard {
    @Override
    public String readSD() {
        return "sd card reading data...";
    }

    @Override
    public void writeToSD(String data) {
        System.out.println("sd card write data:" + data);
    }
}
