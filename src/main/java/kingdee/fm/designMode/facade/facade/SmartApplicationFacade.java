package kingdee.fm.designMode.facade.facade;

import kingdee.fm.designMode.facade.subsystem.AirCondition;
import kingdee.fm.designMode.facade.subsystem.Light;
import kingdee.fm.designMode.facade.subsystem.Televsion;

public class SmartApplicationFacade {

    private Light light;

    private Televsion televsion;

    private AirCondition airCondition;

    public SmartApplicationFacade(){
        this.light = new Light();
        this.televsion = new Televsion();
        this.airCondition = new AirCondition();
    }

    public void controller(String message){
        if(message != null){
            if(message.contains("打开")){
                turnON();
            } else if(message.contains("关闭")){
                turnOFF();
            } else {
                System.out.println("不在操作范围内，请重新输入...");
            }
        }else {
            System.out.println("控制语句为空，请输入控制语句！");
        }
    }

    private void turnON(){
        System.out.println("SmartApplicationFacade trun on Start...");
        light.turnOn();
        airCondition.turnOn();
        televsion.turnOn();
    }

    private void turnOFF(){
        System.out.println("SmartApplicationFacade trun off Start...");
        light.turnOff();
        airCondition.turnOff();
        televsion.turnOff();
    }
}
