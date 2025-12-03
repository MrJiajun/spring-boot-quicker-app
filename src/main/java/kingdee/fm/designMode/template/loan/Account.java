package kingdee.fm.designMode.template.loan;

abstract public class Account {

    public boolean isValidAccount(String account, String passWD){
        System.out.println("账号：" + account + "， 密码：" + passWD);
        if(account != null && account.length()>0 && passWD != null && passWD.length() > 0){
            if(account.equalsIgnoreCase("jiajun_deng") && passWD.equalsIgnoreCase("123456")){
                return true;
            }else {
                return false;
            }
        }else{
          return false;
        }
    }

    public abstract void caculate();

    public void display(){
        System.out.println("显示利息！");
    }

    public void handle(String account, String passWD){
        if(!isValidAccount(account, passWD)){
            System.out.println("账号或者密码错误，请重试！");
            return;
        }else {
            caculate();

            display();
            return;
        }
    }
}
