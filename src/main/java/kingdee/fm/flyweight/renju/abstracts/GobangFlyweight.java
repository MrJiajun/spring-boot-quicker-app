package kingdee.fm.flyweight.renju.abstracts;

public abstract class GobangFlyweight {

    public abstract String getColor();

    public void display(){
        System.out.println("棋子颜色：" + this.getColor());
    }
}
