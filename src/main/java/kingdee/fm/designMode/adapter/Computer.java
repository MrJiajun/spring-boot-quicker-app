package kingdee.fm.designMode.adapter;

import kingdee.fm.designMode.adapter.target.SDCard;

public class Computer {

    public String Read(SDCard sdCard){
        sdCard.writeToSD(sdCard.readSD());
        return sdCard.readSD();
    }
}
