package util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {

    @Test
    void testToTitleCase_lowercase() {
        String input = "computer science";
        String expected = "Computer Science";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_uppercase() {
        String input = "COMPUTER SCIENCE";
        String expected = "Computer Science";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_mixedCase() {
        String input = "cOmPuTeR sCiEnCe";
        String expected = "Computer Science";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_emptyString() {
        String input = "";
        String expected = "";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_nullString() {
        String input = null;
        String expected = null;
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_additionalSpaces() {
        String input = "  computer   science  ";
        String expected = "  Computer   Science  ";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }
}