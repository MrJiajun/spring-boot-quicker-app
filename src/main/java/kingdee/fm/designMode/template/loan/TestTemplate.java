package kingdee.fm.designMode.template.loan;


public class TestTemplate {

    public static void main(String[] args) {
       Account m = new LoanOneMonth();
       m.handle("jajun_deng", "123456");

        System.out.println("----------------------------分割线---------------------------------");

        Account y = new LoanOneYear();
        y.handle("jiajun_deng", "123456");
    }
}
