package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DepartmentTest {

    private Department department = new Department("Math");

    @Test
    public void testConstructorValid() {
        assertEquals("Math", department.getDepartmentName());
        assertNotNull(department.getDepartmentId());
    }

    @Test
    public void testConstructorLowercase() {
        Department result = new Department("computer science");

        assertEquals("Computer Science",
                result.getDepartmentName());
    }

    @Test
    public void testConstructorInvalid() {
        Department result = new Department("Math123");

        assertNull(result.getDepartmentName());
        assertNull(result.getDepartmentId());
    }

    @Test
    public void testConstructorId() {
        Department second = new Department("Science");

        assertNotEquals(department.getDepartmentId(),
                second.getDepartmentId());
    }

    @Test
    public void testDepartmentNameValid() {
        assertTrue(Department.isDepartmentNameValid("Math"));
    }

    @Test
    public void testDepartmentNameSpaces() {
        assertTrue(Department.isDepartmentNameValid(
                "Computer Science"));
    }

    @Test
    public void testDepartmentNameNumbers() {
        assertFalse(Department.isDepartmentNameValid("Math123"));
    }

    @Test
    public void testDepartmentNameSpecialCharacters() {
        assertFalse(Department.isDepartmentNameValid("Math!"));
        assertFalse(Department.isDepartmentNameValid("Math-Science"));
    }

    @Test
    public void testDepartmentNameEmpty() {
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid("   "));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    public void testSetDepartmentNameValid() {
        department.setDepartmentName("Science");

        assertEquals("Science", department.getDepartmentName());
    }

    @Test
    public void testSetDepartmentNameLowercase() {
        department.setDepartmentName("computer science");

        assertEquals("Computer Science",
                department.getDepartmentName());
    }

    @Test
    public void testSetDepartmentNameInvalid() {
        department.setDepartmentName("Science123");

        assertEquals("Math", department.getDepartmentName());
    }

    @Test
    public void testSetDepartmentNameNull() {
        department.setDepartmentName(null);

        assertEquals("Math", department.getDepartmentName());
    }
}
