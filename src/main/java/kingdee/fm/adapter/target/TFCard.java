package kingdee.fm.adapter.target;

public interface TFCard {
    String readTF();

    void writeToTF(String data);
}
