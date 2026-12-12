package util;

public class Util {

    public static String toTitleCase(String str) {

        if (str == null) {
            return null;
        }

        String[] words = str.split(" ");

        String result = "";

        for (String word : words) {

            if (!word.isEmpty()) {

                String firstLetter =
                        word.substring(0, 1).toUpperCase();

                String remainingLetters =
                        word.substring(1).toLowerCase();

                if (!result.isEmpty()) {
                    result += " ";
                }

                result += firstLetter + remainingLetters;
            }
        }

        return result;
    }
}
