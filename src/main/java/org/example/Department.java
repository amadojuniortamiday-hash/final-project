package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import util.Util;

/**
 * Represents a department with an automatically
 * generated ID and a department name.
 */
@Getter
@ToString
@EqualsAndHashCode
public class Department {

    private String departmentId;
    private String departmentName;
    @Getter private static int nextId = 1;

    /**
     * Checks whether a department name is non-empty
     * and contains only letters and spaces.
     *
     * @param departmentName the department name to validate
     * @return true if the department name is valid,
     *         otherwise false
     */
    public static boolean isDepartmentNameValid(String departmentName) {

        if (departmentName == null ||
                departmentName.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    /**
     * Initializes a department with an automatically
     * generated ID and a formatted name if the name is valid.
     *
     * @param departmentName the name of the department
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
            this.departmentName =
                    Util.toTitleCase(departmentName);
        }
    }

    /**
     * Updates the department name if it is valid
     * and converts it to title case.
     *
     * @param departmentName the new department name
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName =
                    Util.toTitleCase(departmentName);
        }
    }
}
