package kingdee.fm.designMode.interpreter;

public class PlusExpression implements Expression{

    private Expression exp1;

    private Expression exp2;

    public PlusExpression(Expression exp1, Expression exp2){
        this.exp1 = exp1;
        this.exp2 = exp2;
    }

    @Override
    public long interpret() {
        return this.exp1.interpret() + this.exp2.interpret();
    }
}
