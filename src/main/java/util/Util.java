package util;

public class Util {

    /**
     * Converts each word in a string to title case.
     * @param str the original string
     * @return the string converted to title case
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            if (i == 0 || str.charAt(i - 1) == ' ') {
                result += str.substring(i, i + 1).toUpperCase();
            } else {
                result += str.substring(i, i + 1).toLowerCase();
            }
        }

        return result;
    }
}