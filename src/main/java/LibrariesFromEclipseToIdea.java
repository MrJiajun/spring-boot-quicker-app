import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LibrariesFromEclipseToIdea {

    private static final String[] libraryFileNames = new String[] { "boslib_for_eas.userlibraries",
            "easlib_for_eas.userlibraries", "weblib_for_eas.userlibraries", "portallib_for_eas.userlibraries",
            "waflib_for_eas.userlibraries" };
    public static void main(String[] paramArrayOfString) throws IOException {
        if(paramArrayOfString != null && paramArrayOfString.length > 0){
            try {
                String str1 = paramArrayOfString[0];
                String str2 = (new File("")).getAbsolutePath();
                String str3 = str2.substring(0, str2.lastIndexOf("eas") - 1).replaceAll("\\\\", "/");
                File file = new File("./ideaLibraries.txt");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write("");
                for (String str5 : libraryFileNames) {
                    StringBuilder stringBuilder1 = new StringBuilder(" <CLASSES>\n");
                    StringBuilder stringBuilder2 = new StringBuilder(" <SOURCES>\n");
                    File file1 = new File("./" + str5);
                    BufferedReader bufferedReader = new BufferedReader(new
                            FileReader(file1));
                    String str4;
                    while (null != (str4 = bufferedReader.readLine())) {
                        if (str4.trim().startsWith("<archive")) {
                            if (str4.contains("path=")) {
                                String str = str4.substring(str4.indexOf("path=")).replaceAll("\\\\", "/");
                                stringBuilder1.append(" <root url=\"jar://").append(str3)
                                        .append(str, str.indexOf('/'), str.indexOf("jar\""))
                                        .append("jar!/\" />\n");
                            }
                            if (str4.contains("source=")) {
                                String str =
                                        str4.substring(str4.indexOf("source=")).replaceAll("\\\\", "/");
                                stringBuilder2.append(" <root url=\"jar://")
                                        .append(str3).append(str, str.indexOf('/'), str.indexOf("jar\""))
                                        .append("jar!/\" />\n");
                            }
                        }
                    }
                    stringBuilder1.append(" </CLASSES>\n <JAVADOC />\n");
                    stringBuilder2.append(" </SOURCES>\n");
                    bufferedWriter.append(" <library name=\"").append(str5.substring(0,
                                    str5.indexOf("."))).append("_").append(str1).append("\">\n").append(stringBuilder1.toString()).
                            append(stringBuilder2.toString()).append(" </library>\n\n");
                    bufferedReader.close();
                }

                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}