package kingdee.fm.designMode.template.loan;

public class LoanOneMonth extends Account{
    @Override
    public void caculate() {
        System.out.println("借款周期为30天，利息为2.6%！");
    }
}
