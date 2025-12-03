package kingdee.fm.designMode.interpreter;

import java.util.Deque;
import java.util.LinkedList;

public class ExpressionInterpreter{

    private Deque<Long> numQue = new LinkedList<Long>();


    public long interpret(String expression)  throws Exception{

        String[] strArry =  expression.split(" ");

        for (int i = (strArry.length + 1) / 2; i < strArry.length; i++ ) {

            String operator = strArry[i];

            boolean isValid = "+".equals(operator) || "-".equals(operator)
                    || "*".equals(operator) || "/".equals(operator);

            if(isValid){
                throw new RuntimeException("操作符非法，请检查");
            }
        }

        return 0;
    }


}
