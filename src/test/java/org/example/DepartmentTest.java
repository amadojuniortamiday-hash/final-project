package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {

    @Test
    void testConstructor_validName() {
        String input = "Science";
        String expected = "Science";

        Department department = new Department(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_lowercaseName() {
        String input = "computer science";
        String expected = "Computer Science";

        Department department = new Department(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_invalidName() {
        String input = "Science123";
        String expected = null;

        Department department = new Department(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(null,
                department.getDepartmentId());
    }

    @Test
    void testConstructor_automaticId() {
        int input = Department.getNextId();
        String expected = String.format("D%02d", input);

        Department department = new Department("Science");
        String result = department.getDepartmentId();

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(input + 1,
                Department.getNextId());
    }

    @Test
    void testIsDepartmentNameValid_letters() {
        String input = "Science";
        boolean expected = true;

        boolean result =
                Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_spaces() {
        String input = "Computer Science";
        boolean expected = true;

        boolean result =
                Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_digits() {
        String input = "Science123";
        boolean expected = false;

        boolean result =
                Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_specialCharacters() {
        String input = "Science@";
        boolean expected = false;

        boolean result =
                Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_emptyName() {
        String input1 = "";
        String input2 = "   ";
        String input3 = null;
        boolean expected = false;

        Assertions.assertEquals(expected,
                Department.isDepartmentNameValid(input1));

        Assertions.assertEquals(expected,
                Department.isDepartmentNameValid(input2));

        Assertions.assertEquals(expected,
                Department.isDepartmentNameValid(input3));
    }

    @Test
    void testSetDepartmentName_validName() {
        Department department = new Department("Science");

        String input = "Mathematics";
        String expected = "Mathematics";

        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_lowercaseName() {
        Department department = new Department("Science");

        String input = "computer science";
        String expected = "Computer Science";

        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_invalidName() {
        Department department = new Department("Science");

        String input = "Math123";
        String expected = "Science";

        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_nullName() {
        Department department = new Department("Science");

        String input = null;
        String expected = "Science";

        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }
}
