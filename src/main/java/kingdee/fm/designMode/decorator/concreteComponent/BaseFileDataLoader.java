package kingdee.fm.designMode.decorator.concreteComponent;

import kingdee.fm.designMode.decorator.abstractComponent.DataLoader;
import org.apache.commons.io.FileUtils;

import java.io.File;

/**
 * 具体组件，重写读写方法
 * */
public class BaseFileDataLoader implements DataLoader {

    private String filepath;

    public BaseFileDataLoader(String filepath){
        this.filepath = filepath;
    }

    @Override
    public String read() {
        try{
            return FileUtils.readFileToString(new File(filepath),"utf-8");
        } catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void write(String data) {
        try{
            FileUtils.writeStringToFile(new File(filepath), "utf-8");
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
