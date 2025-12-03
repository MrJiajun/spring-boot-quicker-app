package kingdee.fm.designMode.visitor;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class VisitorAcceptClient {

    public static void main(String[] args) throws Exception{
        List<Acceptable> products = Arrays.asList
                (new Candy("德芙巧克力", localDate(2024, 10,12),new BigDecimal(10)),
                        new Fruit("榴莲", localDate(2024, 12,26),new BigDecimal(250)),
                        new Wine("衡水老白干", localDate(2020, 10,12),new BigDecimal(600))
                        );

        Visitor visitor = new DisCountVisitor(localDate(2025, 01, 02));
        for (Acceptable product:
             products) {
            product.accept(visitor);
        }
    }
    public static Date localDate(int year, int month, int day) throws ParseException {
        Calendar calendar = Calendar.getInstance();
        calendar.set(calendar.YEAR, year);
        calendar.set(calendar.MONTH, month);
        calendar.set(calendar.DAY_OF_YEAR, day);

        SimpleDateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
        return dft.parse(dft.format(calendar.getTime()));
    }
}
