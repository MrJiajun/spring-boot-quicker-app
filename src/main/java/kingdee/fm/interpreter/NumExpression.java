package kingdee.fm.interpreter;

public class NumExpression implements Expression{

    private long number;

    public NumExpression(long number){
        this.number = number;
    }

    @Override
    public long interpret() {
        return this.number;
    }
}
