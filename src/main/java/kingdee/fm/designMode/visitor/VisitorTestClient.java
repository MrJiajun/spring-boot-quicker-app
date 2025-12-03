package kingdee.fm.designMode.visitor;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class VisitorTestClient {

    public static void main(String[] args) throws Exception {
        Candy candy = new Candy("德芙巧克力", localDate(2024, 10,12),new BigDecimal(10));

        Visitor visitor = new DisCountVisitor(localDate(2025, 01, 01));
        visitor.visit(candy);
    }


    public static Date localDate(int year, int month, int day) throws ParseException{
        Calendar calendar = Calendar.getInstance();
        calendar.set(calendar.YEAR, year);
        calendar.set(calendar.MONTH, month);
        calendar.set(calendar.DAY_OF_YEAR, day);

        SimpleDateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
        return dft.parse(dft.format(calendar.getTime()));
    }

}
