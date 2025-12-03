package kingdee.fm.designMode.interpreter;

import kingdee.fm.designMode.interpreter.Expression;

public class NumExpression implements Expression {

    private long number;

    public NumExpression(long number){
        this.number = number;
    }

    @Override
    public long interpret() {
        return this.number;
    }
}
