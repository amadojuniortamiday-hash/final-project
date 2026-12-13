package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {

    @Test
    void testConstructor_validAddress() {
        Address result = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        Assertions.assertEquals(100, result.getStreetNo());
        Assertions.assertEquals("Main Street", result.getStreet());
        Assertions.assertEquals("Montreal", result.getCity());
        Assertions.assertEquals(Province.QC, result.getProvince());
        Assertions.assertEquals("A1B2C3", result.getPostalCode());
    }

    @Test
    void testConstructor_lowercasePostalCode() {
        String input = "a1b2c3";
        String expected = "A1B2C3";

        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, input);

        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_invalidPostalCode() {
        Address result = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "123456");

        Assertions.assertEquals(0, result.getStreetNo());
        Assertions.assertEquals(null, result.getStreet());
        Assertions.assertEquals(null, result.getCity());
        Assertions.assertEquals(null, result.getProvince());
        Assertions.assertEquals(null, result.getPostalCode());
    }

    @Test
    void testConstructor_nullPostalCode() {
        String input = null;
        String expected = null;

        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, input);

        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_uppercase() {
        String input = "A1B2C3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_lowercase() {
        String input = "a1b2c3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_invalidLength() {
        String input1 = "A1B2C";
        String input2 = "A1B2C34";
        boolean expected = false;

        boolean result1 = Address.isPostalCodeValid(input1);
        boolean result2 = Address.isPostalCodeValid(input2);

        Assertions.assertEquals(expected, result1);
        Assertions.assertEquals(expected, result2);
    }

    @Test
    void testIsPostalCodeValid_invalidFormat() {
        String input1 = "ABCDEF";
        String input2 = "123456";
        String input3 = "A1B2C!";
        boolean expected = false;

        Assertions.assertEquals(expected,
                Address.isPostalCodeValid(input1));

        Assertions.assertEquals(expected,
                Address.isPostalCodeValid(input2));

        Assertions.assertEquals(expected,
                Address.isPostalCodeValid(input3));
    }

    @Test
    void testIsPostalCodeValid_emptyString() {
        String input = "";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_nullString() {
        String input = null;
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_validCode() {
        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        String input = "D4E5F6";
        String expected = "D4E5F6";

        address.setPostalCode(input);
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_lowercaseCode() {
        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        String input = "d4e5f6";
        String expected = "D4E5F6";

        address.setPostalCode(input);
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_invalidCode() {
        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        String input = "123456";
        String expected = "A1B2C3";

        address.setPostalCode(input);
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_nullCode() {
        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        String input = null;
        String expected = "A1B2C3";

        address.setPostalCode(input);
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }
}