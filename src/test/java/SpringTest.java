import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SpringTest {

    public static void main(String[] args) throws UnsupportedEncodingException {
//        BigDecimal amnout = null;
//
//        try{
//            amnout = amnout.multiply(new BigDecimal(2));
//        }catch (Exception e){
//            try{
//                String msg = e.getMessage();
//                System.out.println(msg);
//                e.getCause();
//                e.printStackTrace();
//            }catch (Exception e2){
//                e2.printStackTrace();
//            }
//        }

//        int a = 202512;
//
//        String year = Integer.toString(a).substring(0, 4);
//        String month = Integer.toString(a).substring(4);
//
//        System.out.println(getTimeStr(3));
//
//
//        String name = null;
//
//        name = name == null ? "" : name;
//
//        name.split(",");
//
//
//        System.out.println(name.lastIndexOf("/"));
//        System.out.println(name.lastIndexOf("/")+1);
//        name.substring(name.lastIndexOf("/")+1);
//
//
//        System.out.println(name);
//
//        String str = "  自营凭证电子附件2020年04月02.zip";
//        System.out.println(str);
//
//        System.out.println(str.trim());
//
//        System.out.println(new String(str.getBytes("GBK"), "ISO-8859-1"));



//        String compareField = "{$amountUsed}";
//
//        Pattern pattern = Pattern.compile("\\{\\$(.*?)\\}");
//        Matcher matcher = pattern.matcher(compareField);
//        // 替换所有匹配的内容，保留括号中的部分
//        compareField = matcher.replaceAll("$1");
//        System.out.println(compareField);

//        String compareField = "entry.currency.cu.name";
//        parseBillStr(compareField);



        // 待解码的 Base64 字符串（原始内容为 "Hello World!"）
        String encodedString = "dXNlcjpCNTYzQTk3OTIyRTcxQkU1IGxpY2Vuc2UudXNlcjpkWE5sY2pwQ05UWXpRVGszT1RJeVJUY3hRa1UxSUd4cFkyVnVjMlV1ZFhObGNqcENOVFl6UVRrM09USXlSVGN4UWtVMQ==";

        // 1. 获取 Base64 解码器
        Base64.Decoder decoder = Base64.getDecoder();

        try {
            // 2. 解码为字节数组
            byte[] decodedBytes = decoder.decode(encodedString);

            // 3. 将字节数组转换为原始字符串（根据原始编码格式，这里用 UTF-8）
            String decodedString = new String(decodedBytes, "UTF-8");

            System.out.println("解码前: " + encodedString);
            System.out.println("解码后: " + decodedString);
        } catch (Exception e) {
            System.err.println("解码失败: " + e.getMessage());
        }
    }


    public static String parseBillStr(String compareField) {
        int index = compareField.indexOf(".");

        if(index != -1){
            String curStr = compareField.substring(0, index);

            String lastStr = compareField.substring(index + 1, compareField.length());

            System.out.println("curStr: " + curStr);
            //System.out.println("lastStr: " + lastStr);
            return parseBillStr(lastStr);
        } else{

            System.out.println("compareField: " + compareField);
            return compareField;
        }
    }


    public static String getTimeStr(int hour) {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.HOUR, -hour);

        SimpleDateFormat format2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return "{ts'" + format2.format(calendar.getTime()) + "'}";
    }
}
