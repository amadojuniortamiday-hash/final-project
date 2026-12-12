package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddressTest {

    private Address address = new Address(
            123, "Main Street", "Montreal",
            Province.QC, "A1B2C3");

    @Test
    public void testConstructorValid() {
        assertEquals(123, address.getStreetNo());
        assertEquals("Main Street", address.getStreet());
        assertEquals("Montreal", address.getCity());
        assertEquals(Province.QC, address.getProvince());
        assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    public void testConstructorLowercase() {
        Address result = new Address(
                123, "Main Street", "Montreal",
                Province.QC, "a1b2c3");

        assertEquals("A1B2C3", result.getPostalCode());
    }

    @Test
    public void testConstructorInvalid() {
        Address result = new Address(
                123, "Main Street", "Montreal",
                Province.QC, "123456");

        assertEquals(0, result.getStreetNo());
        assertNull(result.getStreet());
        assertNull(result.getCity());
        assertNull(result.getProvince());
        assertNull(result.getPostalCode());
    }

    @Test
    public void testConstructorNull() {
        Address result = new Address(
                123, "Main Street", "Montreal",
                Province.QC, null);

        assertNull(result.getPostalCode());
    }

    @Test
    public void testPostalCodeUppercase() {
        assertTrue(Address.isPostalCodeValid("A1B2C3"));
    }

    @Test
    public void testPostalCodeLowercase() {
        assertTrue(Address.isPostalCodeValid("a1b2c3"));
    }

    @Test
    public void testPostalCodeLength() {
        assertFalse(Address.isPostalCodeValid("A1B2"));
        assertFalse(Address.isPostalCodeValid("A1B2C3D4"));
    }

    @Test
    public void testPostalCodeFormat() {
        assertFalse(Address.isPostalCodeValid("123456"));
        assertFalse(Address.isPostalCodeValid("ABCDEF"));
        assertFalse(Address.isPostalCodeValid("A1B2C!"));
    }

    @Test
    public void testPostalCodeEmpty() {
        assertFalse(Address.isPostalCodeValid(""));
    }

    @Test
    public void testPostalCodeNull() {
        assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    public void testSetPostalCodeValid() {
        address.setPostalCode("D4E5F6");

        assertEquals("D4E5F6", address.getPostalCode());
    }

    @Test
    public void testSetPostalCodeLowercase() {
        address.setPostalCode("d4e5f6");

        assertEquals("D4E5F6", address.getPostalCode());
    }

    @Test
    public void testSetPostalCodeInvalid() {
        address.setPostalCode("123456");

        assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    public void testSetPostalCodeNull() {
        address.setPostalCode(null);

        assertEquals("A1B2C3", address.getPostalCode());
    }
}
