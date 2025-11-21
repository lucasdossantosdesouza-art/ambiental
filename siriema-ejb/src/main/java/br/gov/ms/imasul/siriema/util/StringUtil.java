package br.gov.ms.imasul.siriema.util;

import java.text.MessageFormat;
import java.text.Normalizer;

public abstract class StringUtil {

    public static boolean compare(String str1, String str2) {
        str1 = Normalizer.normalize(str1, Normalizer.Form.NFKD).replaceAll("[^\\p{ASCII}]", "");
        str2 = Normalizer.normalize(str2, Normalizer.Form.NFKD).replaceAll("[^\\p{ASCII}]", "");

        return str1.equalsIgnoreCase(str2);
    }

    public static String replaceParams(String str, String... params) {
        return formatStrMessage(str, params);
    }

    private static String formatStrMessage(Object msg, Object... params) {
        if (msg == null) {
            return null;
        } else {
            String str = msg.toString();
            return params == null ? str : MessageFormat.format(str, params);
        }
    }


}
