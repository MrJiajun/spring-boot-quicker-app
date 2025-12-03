package kingdee.fm.designMode.decorator.concreteDecorator;

import kingdee.fm.designMode.decorator.abstractComponent.DataLoader;
import kingdee.fm.designMode.decorator.abstractDecorator.DataLoaderDecorator;

import java.util.Base64;

/**
 * 具体装饰类-对文件内容进行加密和解密
 * */
public class EncryptionDataDecorator extends DataLoaderDecorator {

    public EncryptionDataDecorator(DataLoader wrapper) {
        super(wrapper);
    }


    /**
     *
     * */
    public String read(){
        return decode(super.read());
    }

    public void write(String data){
        super.write(data);
    }

    /**
     * 加密
     * */
    private String encode(String data){
        try{
            Base64.Encoder encoder = Base64.getEncoder();
            byte[] bytes = data.getBytes("utf-8");
            String result = encoder.encodeToString(bytes);
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    private String decode(String data){

        try{
            Base64.Decoder decoder = Base64.getDecoder();
            String result = new String(decoder.decode(data), "utf-8");
            return result;
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

}
