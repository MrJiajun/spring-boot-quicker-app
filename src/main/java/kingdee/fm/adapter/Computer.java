package kingdee.fm.adapter;

import kingdee.fm.adapter.target.SDCard;

public class Computer {

    public String Read(SDCard sdCard){
        sdCard.writeToSD(sdCard.readSD());
        return sdCard.readSD();
    }
}
